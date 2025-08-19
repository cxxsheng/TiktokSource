package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.smartslice.UploadCachedLog;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4V, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T4V extends C0T5U {
    public final Object LIZLLL;
    public InterfaceC744940T3x LJ;
    public C0T5N LJFF;
    public PublishModel LJI;
    public C745140T4r LJII;
    public UploadAuthKeyConfig LJIIIIZZ;
    public C0T40 LJIIIZ;
    public long LJIIJ;

    public /* synthetic */ C0T4V() {
        this(PublishNodeTag.UPLOAD);
    }

    public C0T4V(Object obj) {
        super(obj, (List<? extends Object>) CollectionsKt__CollectionsJVMKt.listOf(PublishNodeTag.COMPILE));
        this.LIZLLL = obj;
        this.LJIIJ = -1L;
    }

    @Override // X.C0T5U
    public final void LIZ(C0T4Y fields) {
        String str;
        Intrinsics.checkNotNullParameter(fields, "fields");
        if (C744990T4c.LIZJ(this.LJIIIZ, this.LIZLLL)) {
            return;
        }
        C744980T4b.LJFF(fields);
        InterfaceC744940T3x interfaceC744940T3x = this.LJ;
        C0T5N c0t5n = null;
        if (interfaceC744940T3x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x = null;
        }
        PublishModel publishModel = this.LJI;
        if (publishModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel = null;
        }
        C745140T4r c745140T4r = this.LJII;
        if (c745140T4r == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishId");
            c745140T4r = null;
        }
        C0T5N c0t5n2 = this.LJFF;
        if (c0t5n2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
        } else {
            c0t5n = c0t5n2;
        }
        C744980T4b.LJ(fields, interfaceC744940T3x, publishModel, c745140T4r, c0t5n);
        C744980T4b.LIZLLL(fields);
        if (C2317371Fga.LJIJI.isTeenModeOn()) {
            str = "2";
        } else {
            str = ProfileManager.VERSION;
        }
        fields.LIZLLL("is_child_mode", str);
    }

    @Override // X.C0T5U
    public final void LIZLLL(C0T4Y fields, Object nodeTag, WaveException error) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(error, "error");
        ((Keva) UploadCachedLog.LIZ.getValue()).storeLong("upload_finish_timestamp", System.currentTimeMillis());
        fields.LJ("network_available", NetUtils.LIZJ(C2268221DjV.LIZIZ()));
    }

    @Override // X.C0T5U
    public final void LJFF(C0T4Y fields, Object nodeTag, C0T42 args) {
        CreationData creationData;
        Object next;
        Object next2;
        VideoPublishEditModel videoPublishEditModel;
        Object next3;
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            creationData = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0T40)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0T40)) {
            next = null;
        }
        C0T40 c0t40 = (C0T40) next;
        this.LJIIIZ = c0t40;
        if (C744990T4c.LIZJ(c0t40, this.LIZLLL)) {
            return;
        }
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0T41) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0T41)) {
            next2 = null;
        }
        C0T41 c0t41 = (C0T41) next2;
        if (c0t41 != null) {
            videoPublishEditModel = c0t41.LIZ;
        } else {
            videoPublishEditModel = null;
        }
        Iterator<T> it3 = args.LIZ.iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof C744950T3y) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof C744950T3y)) {
            next3 = null;
        }
        C744950T3y c744950T3y = (C744950T3y) next3;
        if (c744950T3y != null) {
            creationData = c744950T3y.LIZ;
        }
        this.LJ = new C0TEP(videoPublishEditModel, creationData).LIZIZ(0);
        Iterator<T> it4 = args.LIZ.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next4 = it4.next();
            if (next4 instanceof PublishModel) {
                if (next4 != null) {
                    this.LJI = (PublishModel) next4;
                    Iterator<T> it5 = args.LIZ.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        Object next5 = it5.next();
                        if (next5 instanceof C0T5N) {
                            if (next5 != null) {
                                this.LJFF = (C0T5N) next5;
                                Iterator<T> it6 = args.LIZ.iterator();
                                while (true) {
                                    if (!it6.hasNext()) {
                                        break;
                                    }
                                    Object next6 = it6.next();
                                    if (next6 instanceof C745140T4r) {
                                        if (next6 != null) {
                                            this.LJII = (C745140T4r) next6;
                                            Iterator<T> it7 = args.LIZ.iterator();
                                            while (true) {
                                                if (!it7.hasNext()) {
                                                    break;
                                                }
                                                Object next7 = it7.next();
                                                if (next7 instanceof UploadAuthKeyConfig) {
                                                    if (next7 != null) {
                                                        this.LJIIIIZZ = (UploadAuthKeyConfig) next7;
                                                        this.LJIIJ = System.currentTimeMillis();
                                                        return;
                                                    }
                                                }
                                            }
                                            throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig");
                                        }
                                    }
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishId");
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.ClickPublishWaiter");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.PublishModel");
    }

    @Override // X.C0T5U
    public final void LJI(C0T4Y fields, Object nodeTag, Object obj, int i) {
        SynthetiseResult synthetiseResult;
        int i2;
        int i3;
        boolean z;
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        if (C744990T4c.LIZJ(this.LJIIIZ, this.LIZLLL)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = UploadCachedLog.LIZ;
        ((Keva) lazy.getValue()).storeLong("upload_finish_timestamp", jCurrentTimeMillis);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.UploadTaskResult");
        C0T4Z c0t4z = (C0T4Z) obj;
        Object obj2 = ((LinkedHashMap) this.LIZ).get(PublishNodeTag.COMPILE);
        InterfaceC744940T3x interfaceC744940T3x = null;
        if (obj2 instanceof SynthetiseResult) {
            synthetiseResult = (SynthetiseResult) obj2;
        } else {
            synthetiseResult = null;
        }
        UploadAuthKeyConfig uploadAuthKeyConfig = this.LJIIIIZZ;
        if (uploadAuthKeyConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authKeyConfig");
            uploadAuthKeyConfig = null;
        }
        UploadVideoConfig uploadVideoConfig = uploadAuthKeyConfig.a;
        int i4 = -1;
        if (uploadVideoConfig != null) {
            i2 = uploadVideoConfig.g;
        } else {
            i2 = -1;
        }
        fields.LIZ(i2, "video_https_type");
        UploadAuthKeyConfig uploadAuthKeyConfig2 = this.LJIIIIZZ;
        if (uploadAuthKeyConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authKeyConfig");
            uploadAuthKeyConfig2 = null;
        }
        UploadImageConfig uploadImageConfig = uploadAuthKeyConfig2.c;
        if (uploadImageConfig != null) {
            i3 = uploadImageConfig.k;
        } else {
            i3 = -1;
        }
        fields.LIZ(i3, "image_https_type");
        UploadAuthKeyConfig uploadAuthKeyConfig3 = this.LJIIIIZZ;
        if (uploadAuthKeyConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authKeyConfig");
            uploadAuthKeyConfig3 = null;
        }
        UploadImageConfig uploadImageConfig2 = uploadAuthKeyConfig3.d;
        if (uploadImageConfig2 != null) {
            i4 = uploadImageConfig2.k;
        }
        fields.LIZ(i4, "frame_https_type");
        C2317371Fga.LJIILLIIL.getClass();
        fields.LIZ(C20049013Px.LIZLLL(), "download_internet_speed_kbps");
        if (synthetiseResult != null) {
            fields.LIZJ(synthetiseResult.getSyntheticEndMs() - synthetiseResult.getSyntheticStartMs(), "synthetic_dur_ms");
            fields.LIZJ(synthetiseResult.getBeforeCompileMs() - synthetiseResult.getSyntheticStartMs(), "before_compile_cost_ms");
            C744980T4b.LIZIZ(fields, synthetiseResult);
        }
        fields.LIZJ(c0t4z.LIZIZ.LIZ, "upload_wait_click_publish_time_ms");
        fields.LIZJ(c0t4z.LIZIZ.LIZIZ, "upload_wait_time_ms");
        C0T4S c0t4s = c0t4z.LIZIZ;
        long j = (i - c0t4s.LIZ) - c0t4s.LIZIZ;
        fields.LIZJ(j, "upload_pure_duration_ms");
        float f = c0t4z.LIZIZ.LJ / j;
        fields.LIZIZ(f, "upload_speed");
        ((Keva) lazy.getValue()).storeLong("upload_speed", (long) f);
        InterfaceC744940T3x interfaceC744940T3x2 = this.LJ;
        if (interfaceC744940T3x2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x2 = null;
        }
        C744980T4b.LIZJ(fields, interfaceC744940T3x2);
        InterfaceC744940T3x interfaceC744940T3x3 = this.LJ;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x3 = null;
        }
        C744980T4b.LIZ(fields, interfaceC744940T3x3);
        InterfaceC744940T3x interfaceC744940T3x4 = this.LJ;
        if (interfaceC744940T3x4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x4 = null;
        }
        C744980T4b.LJI(fields, interfaceC744940T3x4);
        InterfaceC744940T3x interfaceC744940T3x5 = this.LJ;
        if (interfaceC744940T3x5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
        } else {
            interfaceC744940T3x = interfaceC744940T3x5;
        }
        if (!interfaceC744940T3x.fl() && !interfaceC744940T3x.Sl() && interfaceC744940T3x.Vm().getFilter() == 0 && !interfaceC744940T3x.Un()) {
            z = false;
        } else {
            z = true;
        }
        fields.LJ("is_filter", z);
        C2317371Fga.LJIILLIIL.getClass();
        fields.LIZ(C20049013Px.LIZLLL(), "internet_speed");
        long j2 = -1;
        fields.LIZJ(UploadCachedLog.LIZIZ(-1L), "last_upload_speed");
        fields.LIZ(c0t4z.LIZIZ.LJFF, "adapt_chunk_size");
        fields.LIZJ(c0t4z.LIZIZ.LJI, "edit_upload_duration");
        long jLIZ = UploadCachedLog.LIZ();
        if (jLIZ != -1) {
            j2 = (this.LJIIJ - jLIZ) / 1000;
        }
        fields.LIZJ(j2, "last_time_diff");
    }
}
