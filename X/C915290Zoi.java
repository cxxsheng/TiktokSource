package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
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

/* renamed from: X.0Zoi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915290Zoi implements InterfaceC915380Zor<C1277504sU> {
    public final Context LIZ;
    public final InterfaceC1277404sT LIZIZ;

    @Override // X.InterfaceC915380Zor
    public final List<C1277504sU> LIZ(List<Option> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (final Option option : list) {
                final Context context = this.LIZ;
                final InterfaceC1277404sT interfaceC1277404sT = this.LIZIZ;
                arrayList.add(new FrameLayout(context, option, interfaceC1277404sT) { // from class: X.04sU
                    public Map<Integer, View> a;

                    public final View LIZ(int i) {
                        if (this.a == null) {
                            this.a = new LinkedHashMap();
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            } else {
                                return null;
                            }
                        }
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }

                    @Override // android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.opt1.PreviewOption", "com_bytedance_android_livesdk_feedback_view_option_PreviewOption_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        int i;
                        int i2;
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(option, "option");
                        Intrinsics.checkNotNullParameter(interfaceC1277404sT, "listener");
                        this.a = new LinkedHashMap();
                        View.inflate(context, R.layout.__res_0x7f0d3e32, this);
                        TextView textView = (TextView) LIZ(R.id.sor);
                        String str = option.text;
                        textView.setText(str == null ? "" : str);
                        TextView textView2 = (TextView) LIZ(R.id.sor);
                        Boolean bool = option.negative;
                        Boolean bool2 = Boolean.TRUE;
                        if (Intrinsics.areEqual(bool, bool2)) {
                            i = ViewCompat.MEASURED_STATE_MASK;
                        } else {
                            i = -1;
                        }
                        textView2.setTextColor(i);
                        if (Intrinsics.areEqual(option.negative, bool2)) {
                            i2 = R.drawable.__res_0x7f0861c8;
                        } else {
                            i2 = R.drawable.__res_0x7f0861c9;
                        }
                        LIZ(R.id.root_view).setBackground(C1621630sBy.LJIIJJI(i2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(interfaceC1277404sT, option, 1249));
                    }
                });
            }
            return arrayList;
        }
        return null;
    }

    public C915290Zoi(Context context, C915230Zoc clickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.LIZ = context;
        this.LIZIZ = clickListener;
    }
}
