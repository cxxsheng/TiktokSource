package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.base.OpenFeatureIconCallbackFrom;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462670o3a extends AbstractC1462770o3k<C1462500o3J, C1462660o3Z> {
    public final InterfaceC1462830o3q LIZ;
    public final OpenFeatureIconCallbackFrom LIZIZ;
    public final Function1<C1462500o3J, Unit> LIZJ;

    @Override // X.InterfaceC1462950o42
    public final boolean accept(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (C1624406Hn.LIZ.getValue().booleanValue() && (data instanceof C1462500o3J)) {
            C1462500o3J c1462500o3J = (C1462500o3J) data;
            if (c1462500o3J.getInteractId() == InteractID.InteractLoki.getValue()) {
                try {
                    Integer numValueOf = Integer.valueOf(LiveSeiUtil.INSTANCE.getRawSeiJsonObject(c1462500o3J.u.LJII().g).optInt("version_type"));
                    if (numValueOf != null && numValueOf.intValue() == 1) {
                        return true;
                    }
                    return false;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.vie.del.v3.OpenFeatureTabListItemDebugModeDelegate", "accept", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public C1462670o3a(InterfaceC1462830o3q interfaceC1462830o3q, OpenFeatureIconCallbackFrom callbackFrom) {
        Intrinsics.checkNotNullParameter(callbackFrom, "callbackFrom");
        this.LIZ = interfaceC1462830o3q;
        this.LIZIZ = callbackFrom;
        this.LIZJ = null;
    }

    @Override // X.InterfaceC1462790o3m
    public final RecyclerView.ViewHolder LIZ(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fd5, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        final InterfaceC1462830o3q interfaceC1462830o3q = this.LIZ;
        final OpenFeatureIconCallbackFrom openFeatureIconCallbackFrom = this.LIZIZ;
        return new C1462630o3W(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC1462830o3q, openFeatureIconCallbackFrom) { // from class: X.0o3Z
            public final TextView l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC1462830o3q, openFeatureIconCallbackFrom);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                Intrinsics.checkNotNullParameter(openFeatureIconCallbackFrom, "callbackFrom");
                this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ib_);
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
            @Override // X.C1462630o3W
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void i2(android.widget.TextView r15, com.bytedance.android.live.core.widget.HSImageView r16, android.view.View r17, com.bytedance.android.livesdk.widget.FlowLayout r18, android.view.View r19, X.InterfaceC1462830o3q r20, X.C1462500o3J r21, int r22) {
                /*
                    r14 = this;
                    java.lang.String r0 = "nameView"
                    r6 = r15
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "iconView"
                    r7 = r16
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "actionView"
                    r8 = r17
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "labelLayout"
                    r9 = r18
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.lang.String r0 = "itemView"
                    r10 = r19
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r0 = "item"
                    r12 = r21
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    r13 = r22
                    r11 = r20
                    r5 = r14
                    super.i2(r6, r7, r8, r9, r10, r11, r12, r13)
                    android.widget.TextView r0 = r5.l
                    java.lang.String r2 = "debug_button"
                    if (r0 == 0) goto L3a
                    r0.setTag(r2)
                L3a:
                    android.widget.TextView r0 = r5.l
                    if (r0 == 0) goto L4b
                    Y.ACListenerS11S0301000_30 r3 = new Y.ACListenerS11S0301000_30
                    r8 = 2
                    r4 = r13
                    r5 = r5
                    r6 = r12
                    r7 = r11
                    r3.<init>(r4, r5, r6, r7, r8)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r3)
                L4b:
                    com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell r0 = r12.u
                    java.lang.String r1 = r0.g
                    if (r1 == 0) goto L73
                    com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil r0 = com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil.INSTANCE     // Catch: java.lang.Exception -> L5e
                    org.json.JSONObject r0 = r0.getRawSeiJsonObject(r1)     // Catch: java.lang.Exception -> L5e
                    org.json.JSONObject r1 = r0.optJSONObject(r2)     // Catch: java.lang.Exception -> L5e
                    if (r1 == 0) goto L73
                    goto L6b
                L5e:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.a.l.bro2.o.fea1.vie.del.v3.OpenFeatureTabListItemDebugModeViewHolder"
                    java.lang.String r2 = "biicvhol"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    goto L73
                L6b:
                    java.lang.String r0 = "text"
                    java.lang.String r2 = r1.optString(r0)
                    if (r2 != 0) goto L75
                L73:
                    java.lang.String r2 = "调试"
                L75:
                    int r0 = r2.length()
                    r1 = 0
                    if (r0 <= 0) goto L83
                    android.widget.TextView r0 = r5.l
                    if (r0 == 0) goto L83
                    r0.setText(r2)
                L83:
                    boolean r0 = r12.y
                    if (r0 == 0) goto Lb4
                    android.widget.TextView r0 = r5.l
                    if (r0 == 0) goto L8e
                    r0.setVisibility(r1)
                L8e:
                    android.widget.TextView r1 = r5.i
                    if (r1 == 0) goto L97
                    r0 = 1065353216(0x3f800000, float:1.0)
                    r1.setAlpha(r0)
                L97:
                    android.widget.TextView r1 = r5.i
                    if (r1 == 0) goto La5
                    r0 = 2131100633(0x7f0603d9, float:1.7813653E38)
                    int r0 = X.C1621630sBy.LJ(r0)
                    r1.setTextColor(r0)
                La5:
                    android.widget.TextView r1 = r5.i
                    if (r1 == 0) goto Lb3
                    r0 = 2131257238(0x7f086796, float:1.8131286E38)
                    android.graphics.drawable.Drawable r0 = X.C1621630sBy.LJIIJJI(r0)
                    r1.setBackground(r0)
                Lb3:
                    return
                Lb4:
                    android.widget.TextView r1 = r5.l
                    if (r1 == 0) goto Lbd
                    r0 = 8
                    r1.setVisibility(r0)
                Lbd:
                    android.widget.TextView r1 = r5.i
                    if (r1 == 0) goto Lcb
                    r0 = 2131107186(0x7f061d72, float:1.7826944E38)
                    int r0 = X.C1621630sBy.LJ(r0)
                    r1.setTextColor(r0)
                Lcb:
                    android.widget.TextView r1 = r5.i
                    if (r1 == 0) goto Lb3
                    r0 = 2131257243(0x7f08679b, float:1.8131296E38)
                    android.graphics.drawable.Drawable r0 = X.C1621630sBy.LJIIJJI(r0)
                    r1.setBackground(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1462660o3Z.i2(android.widget.TextView, com.bytedance.android.live.core.widget.HSImageView, android.view.View, com.bytedance.android.livesdk.widget.FlowLayout, android.view.View, X.0o3q, X.0o3J, int):void");
            }
        };
    }

    @Override // X.AbstractC1462770o3k, X.InterfaceC1462790o3m
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object data) {
        AbstractC1462760o3j holder = (AbstractC1462760o3j) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(holder, data);
        Function1<C1462500o3J, Unit> function1 = this.LIZJ;
        if (function1 != null) {
            function1.invoke(data);
        }
    }

    @Override // X.AbstractC1462770o3k
    /* renamed from: LIZJ */
    public final void LIZIZ(AbstractC1462760o3j holder, C1462500o3J data) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(holder, data);
        Function1<C1462500o3J, Unit> function1 = this.LIZJ;
        if (function1 != null) {
            function1.invoke(data);
        }
    }
}
