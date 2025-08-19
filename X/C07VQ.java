package X;

import Y.AObjectS65S0200000_3;
import Y.AObjectS74S1200000_3;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07VQ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07VQ implements C07U1 {
    public final IPaidSceneScope a;
    public String b;
    public IQuality c;
    public Observer<KVData> d;
    public Observer<KVData> e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final InterfaceC1912107Ue LIZ() {
        return (InterfaceC1912107Ue) C07NN.LIZIZ(this.a).Kg(InterfaceC1912107Ue.class);
    }

    @Override // X.C07U1
    public final String Ma() {
        IQuality iQuality = this.c;
        if (iQuality != null) {
            return iQuality.getName();
        }
        return null;
    }

    @Override // X.C07U1
    public final boolean ed1() {
        IQuality iQuality = this.c;
        if (iQuality == null || iQuality.getDisable() != 0) {
            return false;
        }
        return true;
    }

    public final DataCenter getDataCenter() {
        return this.a.getPaidScopeDataProvider().getDataCenter();
    }

    @Override // X.C07U1
    public final String AX0() {
        String subName;
        StringBuilder sb = StringBuilderCache.get();
        IQuality iQuality = this.c;
        String name = null;
        if (iQuality != null) {
            subName = iQuality.getSubName();
        } else {
            subName = null;
        }
        sb.append(subName);
        IQuality iQuality2 = this.c;
        if (iQuality2 != null) {
            name = iQuality2.getName();
        }
        sb.append(name);
        return StringBuilderCache.release(sb);
    }

    public C07VQ(IPaidSceneScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
    }

    @Override // X.C07U1
    public final void init(String sdkKey) {
        IQuality iQualityH1;
        Intrinsics.checkNotNullParameter(sdkKey, "sdkKey");
        if (sdkKey.length() == 0) {
            return;
        }
        InterfaceC1912107Ue interfaceC1912107UeLIZ = LIZ();
        if (interfaceC1912107UeLIZ != null) {
            iQualityH1 = interfaceC1912107UeLIZ.h1(sdkKey);
        } else {
            iQualityH1 = null;
        }
        this.c = iQualityH1;
    }

    public final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidScene[");
        sb.append(this.a.getSceneEnum().name());
        sb.append("](");
        sb.append(hashCode());
        sb.append(')');
        ALogger.i(StringBuilderCache.release(sb), msg);
    }

    @Override // X.C07U1
    public final void N90(C07NM c07nm) {
        String strQ4;
        String str = this.b;
        if (str != null) {
            InterfaceC1912107Ue interfaceC1912107UeLIZ = LIZ();
            if (interfaceC1912107UeLIZ != null) {
                strQ4 = interfaceC1912107UeLIZ.Q4(str, true);
            } else {
                strQ4 = null;
            }
            if (!Intrinsics.areEqual(strQ4, str)) {
                DataCenter dataCenter = getDataCenter();
                dataCenter.removeObserver(this.d);
                dataCenter.removeObserver(this.e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("returnToOriginResolution origin = ");
                sb.append(str);
                LIZIZ(StringBuilderCache.release(sb));
                this.d = new AObjectS74S1200000_3(this, c07nm, str, 1);
                this.e = new AObjectS65S0200000_3(c07nm, this, 13);
                getDataCenter().observe("data_switch_resolution_by_resolution", this.d);
                getDataCenter().observe("cmd_switch_resolution_fail", this.e);
            }
        }
    }

    @Override // X.C07U1
    public final void E90(boolean z, C07NM c07nm) {
        String name;
        String strQ4;
        IQuality iQuality = this.c;
        if (iQuality != null && (name = iQuality.getName()) != null) {
            InterfaceC1912107Ue interfaceC1912107UeLIZ = LIZ();
            if (interfaceC1912107UeLIZ != null) {
                strQ4 = interfaceC1912107UeLIZ.Q4(name, z);
            } else {
                strQ4 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeToPaidResolution origin = ");
            sb.append(strQ4);
            LIZIZ(StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(strQ4, name)) {
                DataCenter dataCenter = getDataCenter();
                dataCenter.removeObserver(this.d);
                dataCenter.removeObserver(this.e);
                this.d = new AObjectS74S1200000_3(this, c07nm, strQ4, 0);
                this.e = new AObjectS65S0200000_3(c07nm, this, 12);
                getDataCenter().observe("data_switch_resolution_by_resolution", this.d);
                getDataCenter().observe("cmd_switch_resolution_fail", this.e);
            }
        }
    }
}
