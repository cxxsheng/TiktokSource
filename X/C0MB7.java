package X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcMediaChoosePreAndPostSelectValidatorsKt;
import com.ss.android.ugc.aweme.memories.cloudalbum.settings.CloudAlbumConfig;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.CheckMediaErr;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MB7, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MB7 implements InterfaceC546900LQf<InterfaceC568000M9j>, InterfaceC547080LQx<InterfaceC568000M9j> {
    public final /* synthetic */ C0LWV a;
    public final Context b;
    public final CloudAlbumConfig c;
    public final long d;
    public final long e;

    @Override // X.InterfaceC546900LQf
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC546900LQf
    public final void LIZJ() {
    }

    @Override // X.InterfaceC546900LQf
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.InterfaceC547080LQx
    public String R91(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        return this.a.R91(data);
    }

    @Override // X.InterfaceC547080LQx
    public Uri Nq0(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.getClass();
        return data.getUri();
    }

    @Override // X.InterfaceC547080LQx
    public String n71(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.getClass();
        return data.getPath();
    }

    @Override // X.InterfaceC547080LQx
    public boolean nz0(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.getClass();
        return C0M9E.LIZLLL(data);
    }

    @Override // X.InterfaceC547080LQx
    public C0GRD us0(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.getClass();
        return data.getSourceType();
    }

    public C0MB7(EcMediaChooseActivity context, CloudAlbumConfig uploadConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uploadConfig, "uploadConfig");
        this.a = InterfaceC547080LQx.LLLLIL;
        this.b = context;
        this.c = uploadConfig;
        long j = 1024;
        this.d = uploadConfig.getMaxMediaSize() * j * j;
        this.e = uploadConfig.getVideoMaxDuration() * 1000;
    }

    @Override // X.InterfaceC546900LQf
    public final Object LJ(InterfaceC568000M9j interfaceC568000M9j, List<? extends InterfaceC568000M9j> list, List<? extends InterfaceC568000M9j> list2, List<? extends InterfaceC568000M9j> list3, boolean z, Continuation continuation) throws Resources.NotFoundException {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.getClass();
        long size = data.getSize();
        String str = "cloud_video";
        if (size > this.d) {
            long j = 1024;
            CheckMediaErr.MediaTooLarge mediaTooLarge = new CheckMediaErr.MediaTooLarge((size / j) / j, this.c.getMaxMediaSize());
            if (z) {
                if (!C0M9E.LIZLLL(data)) {
                    str = "cloud_photo";
                }
                EcMob.LJIJI(str, mediaTooLarge);
                EcMediaChoosePreAndPostSelectValidatorsKt.LIZ(this.b, mediaTooLarge);
            }
            return Boxing.boxBoolean(false);
        }
        this.a.getClass();
        if (C0M9E.LIZLLL(data)) {
            this.a.getClass();
            long duration = data.getDuration();
            if (duration > this.e) {
                CheckMediaErr.VideoTooLong videoTooLong = new CheckMediaErr.VideoTooLong(duration / 1000, this.c.getVideoMaxDuration());
                if (z) {
                    if (!C0M9E.LIZLLL(data)) {
                        str = "cloud_photo";
                    }
                    EcMob.LJIJI(str, videoTooLong);
                    EcMediaChoosePreAndPostSelectValidatorsKt.LIZ(this.b, videoTooLong);
                }
                return Boxing.boxBoolean(false);
            }
        }
        return Boxing.boxBoolean(true);
    }
}
