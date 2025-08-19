package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.channel.CmdManager;
import com.bytedance.oscar.channel.model.OptionModel;
import com.bytedance.oscar.common.lifecircle.AppLifeCircleMgr;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.threads.OscarDispatcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XeL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857900XeL extends C858150Xek {
    public final /* synthetic */ EditText b;

    public C857900XeL(EditText editText) {
        this.b = editText;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        CmdManager.LJJI.getClass();
        if (!CmdManager.LJIIZILJ && !Intrinsics.areEqual(charSequence.toString(), this.a) && !TextUtils.isEmpty(charSequence.toString())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTextChanged:");
            sb.append(charSequence);
            LLog.LIZIZ("EditTextCapture", StringBuilderCache.release(sb), new Object[0]);
            this.a = charSequence.toString();
            if (CmdManager.LJJIFFI()) {
                OscarDispatcher.LJI.getClass();
                OscarDispatcher.LIZ().execute(new Runnable() { // from class: X.0XeN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        OptionModel optionModel = new OptionModel();
                        optionModel.setOperationType("input_text");
                        optionModel.setDelay(1);
                        optionModel.setData(new OptionModel.Data());
                        OptionModel.Data data = optionModel.getData();
                        if (data != null) {
                            data.setId(this.a.b.getId());
                        }
                        OptionModel.Data data2 = optionModel.getData();
                        if (data2 != null) {
                            data2.setText(this.a.a);
                        }
                        OptionModel.Data data3 = optionModel.getData();
                        if (data3 != null) {
                            int id = this.a.b.getId();
                            Context context = this.a.b.getContext();
                            Intrinsics.checkExpressionValueIsNotNull(context, "editText.context");
                            data3.setResourceName(C857960XeR.LIZ(id, context));
                        }
                        CmdManager.LJJI.getClass();
                        CmdManager.LJIILIIL.add(optionModel);
                    }
                });
            }
            if (CmdManager.LJ()) {
                AppLifeCircleMgr.g.getClass();
                Activity topActivity = AppLifeCircleMgr.getTopActivity();
                if (topActivity == null) {
                    Intrinsics.throwNpe();
                }
                Window window = topActivity.getWindow();
                Intrinsics.checkExpressionValueIsNotNull(window, "AppLifeCircleMgr.topActivity!!.window");
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "AppLifeCircleMgr.topActivity!!.window.decorView");
                Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView(), "AppLifeCircleMgr.topActi…window.decorView.rootView");
                OptionModel.Data data = new OptionModel.Data();
                data.setText(this.a);
                data.setId(this.b.getId());
                int id = this.b.getId();
                Context context = this.b.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "editText.context");
                data.setResourceName(C857960XeR.LIZ(id, context));
            }
        }
    }
}
