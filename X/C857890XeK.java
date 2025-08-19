package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.channel.CmdManager;
import com.bytedance.oscar.channel.model.OptionModel;
import com.bytedance.oscar.common.lifecircle.AppLifeCircleMgr;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.threads.OscarDispatcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XeK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857890XeK {
    public static View LIZ;
    public static final Map<Integer, TextWatcher> LIZIZ = new LinkedHashMap();
    public static final ViewTreeObserverOnWindowAttachListenerC857970XeS LIZJ = new ViewTreeObserver.OnWindowAttachListener() { // from class: X.0XeS
        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public final void onWindowAttached() {
            View viewFindFocus;
            View view = C857890XeK.LIZ;
            if (view != null) {
                viewFindFocus = view.findFocus();
            } else {
                viewFindFocus = null;
            }
            C857890XeK.LIZ(viewFindFocus);
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public final void onWindowDetached() {
            View view = C857890XeK.LIZ;
            if (view != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnWindowAttachListener(C857890XeK.LIZJ);
                }
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                if (viewTreeObserver2 != null) {
                    viewTreeObserver2.removeOnGlobalFocusChangeListener(C857890XeK.LIZLLL);
                }
            }
        }
    };
    public static final ViewTreeObserverOnGlobalFocusChangeListenerC858160Xel LIZLLL = ViewTreeObserverOnGlobalFocusChangeListenerC858160Xel.a;

    public static void LIZ(View view) {
        Object objLIZ;
        if (view instanceof EditText) {
            EditText editText = (EditText) view;
            Map<Integer, TextWatcher> map = LIZIZ;
            TextWatcher c857900XeL = (TextWatcher) ((LinkedHashMap) map).get(Integer.valueOf(editText.getId()));
            if (c857900XeL == null) {
                c857900XeL = new C857900XeL(editText);
                map.put(Integer.valueOf(editText.getId()), c857900XeL);
            }
            editText.removeTextChangedListener(c857900XeL);
            editText.addTextChangedListener(c857900XeL);
            Object objLIZ2 = C633702Sm.LIZ(TextView.class, editText, "mEditor");
            Object obj = null;
            if (objLIZ2 != null && (objLIZ = C633702Sm.LIZ(objLIZ2.getClass(), objLIZ2, "mInputContentType")) != null) {
                Object objLIZ3 = C633702Sm.LIZ(objLIZ.getClass(), objLIZ, "onEditorActionListener");
                if (objLIZ3 instanceof TextView.OnEditorActionListener) {
                    obj = objLIZ3;
                }
                final TextView.OnEditorActionListener onEditorActionListener = (TextView.OnEditorActionListener) obj;
                if (onEditorActionListener != null && !(onEditorActionListener instanceof C857880XeJ)) {
                    editText.setOnEditorActionListener(new TextView.OnEditorActionListener(onEditorActionListener) { // from class: X.0XeJ
                        public final TextView.OnEditorActionListener a;

                        {
                            this.a = onEditorActionListener;
                        }

                        @Override // android.widget.TextView.OnEditorActionListener
                        public final boolean onEditorAction(final TextView textView, final int i, KeyEvent keyEvent) {
                            CmdManager.LJJI.getClass();
                            if (CmdManager.LJJIFFI()) {
                                OscarDispatcher.LJI.getClass();
                                OscarDispatcher.LIZ().execute(new Runnable() { // from class: X.0XeM
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        CmdManager.LJJI.getClass();
                                        CmdManager.OscarOptionCopyOnWriteArrayList oscarOptionCopyOnWriteArrayList = CmdManager.LJIILIIL;
                                        TextView textView2 = textView;
                                        int i2 = i;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("insert generateSearchKey:");
                                        sb.append(i2);
                                        LLog.LIZJ("CmdManager", StringBuilderCache.release(sb), new Object[0]);
                                        OptionModel optionModel = new OptionModel();
                                        optionModel.setOperationType("key_ime");
                                        optionModel.setDelay(1);
                                        optionModel.setData(new OptionModel.Data());
                                        OptionModel.Data data = optionModel.getData();
                                        if (data != null) {
                                            data.setId(textView2.getId());
                                        }
                                        OptionModel.Data data2 = optionModel.getData();
                                        if (data2 != null) {
                                            data2.setActionId(i2);
                                        }
                                        OptionModel.Data data3 = optionModel.getData();
                                        if (data3 != null) {
                                            int id = textView2.getId();
                                            Context context = textView2.getContext();
                                            Intrinsics.checkExpressionValueIsNotNull(context, "view.context");
                                            data3.setResourceName(C857960XeR.LIZ(id, context));
                                        }
                                        oscarOptionCopyOnWriteArrayList.add(optionModel);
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
                            }
                            return this.a.onEditorAction(textView, i, keyEvent);
                        }
                    });
                }
            }
        }
    }
}
