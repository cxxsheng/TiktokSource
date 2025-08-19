package com.bytedance.android.live.broadcast;

import X.C04YA;
import X.C0QJQ;
import X.C0QK2;
import X.C1487450ohY;
import X.InterfaceC1450020njB;
import X.InterfaceC1450140njN;
import X.InterfaceC1450170njQ;
import X.InterfaceC1452270nmo;
import X.InterfaceC639450Ovs;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.scope.BroadcastOnlyGlobalScope;
import com.bytedance.android.live.broadcast.widget.StreamWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.setting.NewShellFragmentConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class BroadcastStreamFragment extends C04YA implements InterfaceC1450170njQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f5565m = 0;
    public C0QK2 d;
    public LiveMode e;
    public StreamUrlExtra f;
    public String g;
    public DataCenter j;
    public StreamWidget l;
    public Map<Integer, View> c = new LinkedHashMap();
    public Boolean h = Boolean.FALSE;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 10));

    public static void uV(InterfaceC639450Ovs interfaceC639450Ovs, String str) {
        if (HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs)) {
            interfaceC639450Ovs.resume(str);
            return;
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.resume(str);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
        extraInfo.setHashTokenValue(1318141683);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200004, "com/bytedance/android/live/pushstream/ILiveStream", "resume", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.resume(str);
    }

    @Override // X.InterfaceC1450170njQ
    public final void P1(LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/BroadcastStreamFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BroadcastStreamFragment";
    }

    @Override // X.InterfaceC1450170njQ
    public final DataCenter getDataCenter() {
        DataCenter dataCenter = this.j;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            return null;
        }
        return dataCenter;
    }

    @Override // X.InterfaceC1450170njQ
    public final InterfaceC639450Ovs getLiveStream() {
        StreamWidget streamWidget = this.l;
        if (streamWidget == null) {
            return null;
        }
        return streamWidget.i;
    }

    public final WidgetManager getWidgetManager() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (WidgetManager) value;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1487450ohY.LJ(0L, "BroadcastStreamFragment");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // X.InterfaceC1450170njQ
    public final InterfaceC1450140njN rL() {
        StreamWidget streamWidget = this.l;
        if (streamWidget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("streamWidget");
            return null;
        }
        return streamWidget;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        InterfaceC639450Ovs liveStream;
        super.onPause();
        C0QK2 c0qk2 = this.d;
        if (c0qk2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBroadcastShellFragment");
            c0qk2 = null;
        }
        if (!c0qk2.LLJILJIL() && (liveStream = getLiveStream()) != null) {
            liveStream.pause("live pause");
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C0QK2 c0qk2 = this.d;
        C0QK2 c0qk22 = null;
        if (c0qk2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBroadcastShellFragment");
            c0qk2 = null;
        }
        if (!c0qk2.LLJILJIL()) {
            if (C0QJQ.LIZ.getValue().booleanValue() && Intrinsics.areEqual(this.h, Boolean.TRUE)) {
                C0QK2 c0qk23 = this.d;
                if (c0qk23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBroadcastShellFragment");
                } else {
                    c0qk22 = c0qk23;
                }
                if (c0qk22.LLJILLL()) {
                    InterfaceC639450Ovs liveStream = getLiveStream();
                    if (liveStream != null) {
                        uV(liveStream, "live_resume_in_preview");
                        return;
                    }
                    return;
                }
            }
            InterfaceC639450Ovs liveStream2 = getLiveStream();
            if (liveStream2 != null) {
                uV(liveStream2, "live resume");
            }
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        DataCenter dataCenterCreate;
        InterfaceC1452270nmo interfaceC1452270nmoLIZIZ;
        super.onCreate(bundle);
        C0QK2 c0qk2 = null;
        if (NewShellFragmentConfig.LIZ()) {
            Bundle arguments = getArguments();
            long j = 0;
            if (arguments != null) {
                j = arguments.getLong("extra_live_start_session_code", 0L);
            }
            ScopeManager scopeManager = ScopeManager.LIZ;
            BroadcastOnlyGlobalScope.Companion companion = BroadcastOnlyGlobalScope.Companion;
            scopeManager.getClass();
            InterfaceC1450020njB interfaceC1450020njB = (InterfaceC1450020njB) ScopeManager.LJFF(companion, InterfaceC1450020njB.class);
            if (interfaceC1450020njB == null || (interfaceC1452270nmoLIZIZ = interfaceC1450020njB.LIZIZ(j)) == null || (dataCenterCreate = interfaceC1452270nmoLIZIZ.LIZIZ()) == null) {
                dataCenterCreate = DataCenter.create(ViewModelProviders.of(this), this);
                Intrinsics.checkNotNullExpressionValue(dataCenterCreate, "create(...)");
            }
            this.j = dataCenterCreate;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stream-sessionCode = ");
            sb.append(j);
            sb.append(" datacenter = ");
            DataCenter dataCenter = this.j;
            if (dataCenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter = null;
            }
            sb.append(dataCenter.hashCode());
            ALogger.i("BroadcastScopeTag", StringBuilderCache.release(sb));
        } else {
            DataCenter dataCenterCreate2 = DataCenter.create(ViewModelProviders.of(this), this);
            Intrinsics.checkNotNullExpressionValue(dataCenterCreate2, "create(...)");
            this.j = dataCenterCreate2;
        }
        C1487450ohY.LJII("BroadcastStreamFragment");
        C0QK2 c0qk22 = this.d;
        if (c0qk22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBroadcastShellFragment");
        } else {
            c0qk2 = c0qk22;
        }
        this.h = Boolean.valueOf(c0qk2.Vt());
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r13, android.os.Bundle r14) {
        /*
            r12 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            super.onViewCreated(r13, r14)
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r2 = r12.e
            java.lang.String r4 = "liveMode"
            r1 = 0
            if (r2 != 0) goto L13
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r2 = r1
        L13:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO
            java.lang.String r3 = "mBroadcastShellFragment"
            if (r2 == r0) goto La3
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r2 = r12.e
            if (r2 != 0) goto L21
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r2 = r1
        L21:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.MEDIA
            if (r2 == r0) goto La3
            X.0QIe r5 = new X.0QIe
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra r6 = new com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra
            r6.<init>()
            java.lang.String r7 = r12.g
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r8 = r12.e
            if (r8 != 0) goto L36
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r8 = r1
        L36:
            X.0QK2 r9 = r12.d
            if (r9 != 0) goto L3e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r9 = r1
        L3e:
            com.bytedance.ies.sdk.widgets.WidgetManager r10 = r12.getWidgetManager()
            r5.<init>(r6, r7, r8, r9, r10)
        L45:
            r12.l = r5
            com.bytedance.ies.sdk.widgets.WidgetManager r2 = r12.getWidgetManager()
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r12.j
            if (r0 != 0) goto L55
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        L55:
            r2.setDataCenter(r0)
            com.bytedance.ies.sdk.widgets.WidgetManager r4 = r12.getWidgetManager()
            java.util.Map<java.lang.Integer, android.view.View> r0 = r12.c
            if (r0 != 0) goto L67
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r12.c = r0
        L67:
            java.util.Map<java.lang.Integer, android.view.View> r3 = r12.c
            r2 = 2131404477(0x7f0aa6bd, float:1.8429922E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.lang.Object r3 = r3.get(r0)
            android.view.View r3 = (android.view.View) r3
            if (r3 != 0) goto L8f
            android.view.View r0 = r12.getView()
            if (r0 == 0) goto La1
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r2)
            if (r3 == 0) goto La1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.util.Map<java.lang.Integer, android.view.View> r0 = r12.c
            r0.put(r2, r3)
        L8f:
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            com.bytedance.android.live.broadcast.widget.StreamWidget r0 = r12.l
            if (r0 != 0) goto L9f
            java.lang.String r0 = "streamWidget"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L9a:
            r0 = 1
            r4.load(r3, r1, r0)
            return
        L9f:
            r1 = r0
            goto L9a
        La1:
            r3 = r1
            goto L8f
        La3:
            com.bytedance.android.live.broadcast.widget.VideoStreamWidget r5 = new com.bytedance.android.live.broadcast.widget.VideoStreamWidget
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra r6 = new com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra
            r6.<init>()
            java.lang.String r7 = r12.g
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r8 = r12.e
            if (r8 != 0) goto Lb4
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r8 = r1
        Lb4:
            X.0QK2 r9 = r12.d
            if (r9 != 0) goto Lbc
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r9 = r1
        Lbc:
            com.bytedance.ies.sdk.widgets.WidgetManager r10 = r12.getWidgetManager()
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra r0 = r12.f
            if (r0 != 0) goto Lca
            java.lang.String r0 = "streamUrlExtra"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        Lca:
            kotlin.Pair r11 = r0.getRatio()
            r5.<init>(r6, r7, r8, r9, r10, r11)
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.BroadcastStreamFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d38b1, viewGroup, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
