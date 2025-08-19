package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feedback.Option;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zp3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915500Zp3 implements InterfaceC915380Zor<C0B82> {
    public final Context LIZ;
    public final C0B83 LIZIZ;

    @Override // X.InterfaceC915380Zor
    public final List<C0B82> LIZ(List<Option> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (final Option option : list) {
                final Context context = this.LIZ;
                final C0B83 c0b83 = this.LIZIZ;
                arrayList.add(new C0B80(context, option, c0b83) { // from class: X.0B82
                    public Map<Integer, View> d;

                    @Override // X.C0B80
                    public int getLayoutId() {
                        return R.layout.__res_0x7f0d3e30;
                    }

                    @Override // X.C0B80, X.InterfaceC915550Zp8
                    public final void LIZ() {
                        this.c = true;
                        LIZLLL(R.id.root_view).setBackgroundResource(R.drawable.__res_0x7f0861c5);
                    }

                    @Override // X.C0B80, X.InterfaceC915550Zp8
                    public final void LIZIZ() {
                        this.c = false;
                        LIZLLL(R.id.root_view).setBackgroundResource(R.drawable.__res_0x7f0861c6);
                    }

                    public final View LIZLLL(int i) {
                        if (this.d == null) {
                            this.d = new LinkedHashMap();
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            } else {
                                return null;
                            }
                        }
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }

                    @Override // X.C0B80, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.opt1.MultipleOption", "com_bytedance_android_livesdk_feedback_view_option_MultipleOption_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, option, c0b83);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(option, "option");
                        Intrinsics.checkNotNullParameter(c0b83, "listener");
                        this.d = new LinkedHashMap();
                        View.inflate(context, getLayoutId(), this);
                        TextView textView = (TextView) LIZLLL(R.id.sor);
                        String str = option.text;
                        textView.setText(str == null ? "" : str);
                    }
                });
            }
            return arrayList;
        }
        return null;
    }

    public C915500Zp3(Context context, C0B83 selectListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selectListener, "selectListener");
        this.LIZ = context;
        this.LIZIZ = selectListener;
    }
}
