package X;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.ui.common.loader.BulletContainerLoader;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0gD9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1161080gD9 implements InterfaceC1161100gDB {
    public final /* synthetic */ BulletContext LIZ;
    public final /* synthetic */ BulletContainerLoader LIZIZ;
    public final /* synthetic */ Uri LIZJ;
    public final /* synthetic */ Bundle LIZLLL;
    public final /* synthetic */ IBulletLifeCycle LJ;

    public final void LIZIZ() {
        BulletLogger.INSTANCE.printLog("all task ready", LogLevel.I, "");
        this.LIZ.getContainerContext().LJIILIIL.setLoaderTasksReady(Boolean.TRUE);
    }

    @Override // X.InterfaceC1161100gDB
    public final void onInitSuccess() {
        BulletLogger.INSTANCE.printLog("loader task run success", LogLevel.I, "");
        this.LIZ.getContainerContext().LJIILIIL.setDuration(System.currentTimeMillis() - this.LIZ.getContainerContext().LJIILIIL.getDuration());
        this.LIZ.getContainerContext().LJIILIIL.setLoaderResult(Boolean.TRUE);
        this.LIZIZ.LIZJ(this.LIZ, this.LIZJ, this.LIZLLL, this.LJ);
    }

    @Override // X.InterfaceC1161100gDB
    public final void LIZ(int i, C1161070gD8 c1161070gD8) {
        String str;
        Integer numValueOf;
        String str2;
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loader task :");
        Integer numValueOf2 = null;
        if (c1161070gD8 != null) {
            str = c1161070gD8.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" run failed, errorCode : ");
        sb.append(i);
        sb.append(", statusCode:");
        if (c1161070gD8 != null) {
            numValueOf = Integer.valueOf(c1161070gD8.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
        this.LIZ.getContainerContext().LJIILIIL.setLoaderResult(Boolean.FALSE);
        IBulletLifeCycle iBulletLifeCycle = this.LJ;
        Uri uri = this.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loader task :");
        if (c1161070gD8 != null) {
            str2 = c1161070gD8.LIZIZ;
        } else {
            str2 = null;
        }
        sb2.append(str2);
        sb2.append(" init failed, errorCode : ");
        sb2.append(i);
        sb2.append(", statusCode:");
        if (c1161070gD8 != null) {
            numValueOf2 = Integer.valueOf(c1161070gD8.LIZ);
        }
        sb2.append(numValueOf2);
        iBulletLifeCycle.onLoadFail(uri, new Throwable(StringBuilderCache.release(sb2)));
    }

    public C1161080gD9(BulletContext bulletContext, BulletContainerLoader bulletContainerLoader, Uri uri, Bundle bundle, IBulletLifeCycle iBulletLifeCycle) {
        this.LIZ = bulletContext;
        this.LIZIZ = bulletContainerLoader;
        this.LIZJ = uri;
        this.LIZLLL = bundle;
        this.LJ = iBulletLifeCycle;
    }
}
