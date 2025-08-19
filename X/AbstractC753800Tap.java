package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderListener;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Tap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC753800Tap extends AbstractC753930Tb2 {
    public abstract String LIZLLL();

    public abstract String LJ(CoverPublishModel coverPublishModel, InterfaceC744940T3x interfaceC744940T3x);

    public abstract boolean LJFF(CoverPublishModel coverPublishModel, InterfaceC744940T3x interfaceC744940T3x);

    public abstract void LJII(C0R93 c0r93, BDImageInfo bDImageInfo);

    public Object LJIIIIZZ() {
        return null;
    }

    public abstract void LJIIJ(BDImageUploader bDImageUploader, UploadImageConfig uploadImageConfig);

    public static final void LJIIIZ(Ref.BooleanRef booleanRef, String str) {
        if (!booleanRef.element) {
            return;
        }
        C0TIW c0tiw = C0TIW.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverInfoUploader ");
        sb.append(str);
        c0tiw.LJIIJ(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC753930Tb2
    public void LIZJ(final C0T42 args, C0R93 nodeCallback) {
        Object next;
        VideoPublishEditModel videoPublishEditModel;
        Object next2;
        CreationData creationData;
        BDImageUploader bDImageUploader;
        final WaveNode.StartNodeCallback startNodeCallback;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next3 = it.next();
            if (next3 instanceof UploadAuthKeyConfig) {
                if (next3 != null) {
                    UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) next3;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (next instanceof C0T41) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof C0T41)) {
                        next = null;
                    }
                    C0T41 c0t41 = (C0T41) next;
                    if (c0t41 != null) {
                        videoPublishEditModel = c0t41.LIZ;
                    } else {
                        videoPublishEditModel = null;
                    }
                    Iterator<T> it3 = args.LIZ.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            if (next2 instanceof C744950T3y) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    if (!(next2 instanceof C744950T3y)) {
                        next2 = null;
                    }
                    C744950T3y c744950T3y = (C744950T3y) next2;
                    if (c744950T3y != null) {
                        creationData = c744950T3y.LIZ;
                    } else {
                        creationData = null;
                    }
                    InterfaceC744940T3x interfaceC744940T3xLIZ = new C0TEP(videoPublishEditModel, creationData).LIZ();
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    Object objLJIIIIZZ = LJIIIIZZ();
                    if (objLJIIIIZZ != null) {
                        ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(objLJIIIIZZ, true);
                        return;
                    }
                    CoverPublishModel coverPublishModel = interfaceC744940T3xLIZ.getCoverPublishModel();
                    if (!LJFF(coverPublishModel, interfaceC744940T3xLIZ)) {
                        LJIIIZ(booleanRef, "coverPublishModel is invalid, skip current Task");
                        ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, true);
                        return;
                    }
                    String strLJ = LJ(coverPublishModel, interfaceC744940T3xLIZ);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get cover filePath Success, cropFilePath: ");
                    sb.append(strLJ);
                    LJIIIZ(booleanRef, StringBuilderCache.release(sb));
                    final long jElapsedRealtime = SystemClock.elapsedRealtime();
                    UploadImageConfig uploadImageConfig = uploadAuthKeyConfig.c;
                    if (uploadImageConfig == null) {
                        uploadImageConfig = uploadAuthKeyConfig.d;
                    }
                    try {
                        Intrinsics.checkNotNull(uploadImageConfig);
                        UploadSettingConfig uploadSettingConfig = uploadAuthKeyConfig.b;
                        Intrinsics.checkNotNullExpressionValue(uploadSettingConfig, "uploadSettingConfig");
                        final BDImageUploader bDImageUploaderLJ = C21442218oz.LJ(uploadImageConfig, uploadSettingConfig, "CoverImageFuture");
                        try {
                            startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
                            bDImageUploader = bDImageUploaderLJ;
                        } catch (Exception e) {
                            e = e;
                            bDImageUploader = bDImageUploaderLJ;
                        }
                        try {
                            final UploadImageConfig uploadImageConfig2 = uploadImageConfig;
                            bDImageUploaderLJ.setListener(new BDImageUploaderListener(this, startNodeCallback, args, jElapsedRealtime, booleanRef, uploadImageConfig2) { // from class: X.0Tat
                                public final /* synthetic */ AbstractC753800Tap LIZIZ;
                                public final /* synthetic */ C0R93 LIZJ;
                                public final /* synthetic */ C0T42 LIZLLL;
                                public final /* synthetic */ long LJ;
                                public final /* synthetic */ Ref.BooleanRef LJFF;

                                @Override // com.ss.bduploader.BDImageUploaderListener
                                public final int imageUploadCheckNetState(int i, int i2) {
                                    return C532740Ko9.LIZIZ("CoverUploadTask");
                                }

                                @Override // com.ss.bduploader.BDImageUploaderListener
                                public final void onLog(int i, int i2, String str) {
                                    C1G59.LJIILJJIL(C0GHI.LIZIZ, "ttmn", str);
                                }

                                @Override // com.ss.bduploader.BDImageUploaderListener
                                public final void onNotify(int i, long j, BDImageInfo info) {
                                    Object next4;
                                    Object next5;
                                    Intrinsics.checkNotNullParameter(info, "info");
                                    if (i != 0) {
                                        CreationData creationData2 = null;
                                        if (i != 6) {
                                            if (i == 7) {
                                                this.LIZ.close();
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("cover text image upload failed ... error code : ");
                                                sb2.append(info.mErrorCode);
                                                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(StringBuilderCache.release(sb2));
                                                this.LIZJ.LIZJ((int) info.mErrorCode, illegalArgumentException);
                                                C504510Jji.LIZ(this.LIZIZ.LIZLLL(), illegalArgumentException);
                                                C1374160lkp.LIZJ();
                                                Ref.BooleanRef booleanRef2 = this.LJFF;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("upload cover image failed, error code: ");
                                                sb3.append(info.mErrorCode);
                                                AbstractC753800Tap.LJIIIZ(booleanRef2, StringBuilderCache.release(sb3));
                                                AbstractC753800Tap abstractC753800Tap = this.LIZIZ;
                                                Iterator<T> it4 = this.LIZLLL.LIZ.iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        next5 = it4.next();
                                                        if (next5 instanceof C744950T3y) {
                                                            break;
                                                        }
                                                    } else {
                                                        next5 = null;
                                                        break;
                                                    }
                                                }
                                                if (!(next5 instanceof C744950T3y)) {
                                                    next5 = null;
                                                }
                                                C744950T3y c744950T3y2 = (C744950T3y) next5;
                                                if (c744950T3y2 != null) {
                                                    creationData2 = c744950T3y2.LIZ;
                                                }
                                                long j2 = this.LJ;
                                                abstractC753800Tap.getClass();
                                                AbstractC753800Tap.LJI(creationData2, true, j2);
                                                return;
                                            }
                                            return;
                                        }
                                        this.LIZ.close();
                                        this.LIZIZ.LJII(this.LIZJ, info);
                                        C1374160lkp.LIZJ();
                                        AbstractC753800Tap.LJIIIZ(this.LJFF, "upload cover image success");
                                        C504510Jji.LIZIZ(this.LIZIZ.LIZLLL());
                                        AbstractC753800Tap abstractC753800Tap2 = this.LIZIZ;
                                        Iterator<T> it5 = this.LIZLLL.LIZ.iterator();
                                        while (true) {
                                            if (it5.hasNext()) {
                                                next4 = it5.next();
                                                if (next4 instanceof C744950T3y) {
                                                    break;
                                                }
                                            } else {
                                                next4 = null;
                                                break;
                                            }
                                        }
                                        if (!(next4 instanceof C744950T3y)) {
                                            next4 = null;
                                        }
                                        C744950T3y c744950T3y3 = (C744950T3y) next4;
                                        if (c744950T3y3 != null) {
                                            creationData2 = c744950T3y3.LIZ;
                                        }
                                        long j3 = this.LJ;
                                        abstractC753800Tap2.getClass();
                                        AbstractC753800Tap.LJI(creationData2, false, j3);
                                        return;
                                    }
                                    C1374160lkp.LIZJ();
                                }
                            });
                            LJIIJ(bDImageUploaderLJ, uploadImageConfig);
                            bDImageUploader.setFilePath(1, new String[]{strLJ});
                            bDImageUploader.start();
                            return;
                        } catch (Exception e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.abs35", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            bDImageUploader.close();
                            throw e;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.abs35", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        C1G59.LJIIIZ(C0GHI.LIZIZ, th);
                        ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-234, th);
                        C504510Jji.LIZ(LIZLLL(), th);
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig");
    }

    public static void LJI(CreationData creationData, final boolean z, final long j) {
        if (creationData != null && !CreationReviewerExtKt.j(creationData) && !CreationReviewerExtKt.LLLLLJIL(creationData) && !CreationReviewerExtKt.LLZZZIL(creationData)) {
            CreativeMonitorExperiment.LJII("aweme_publish_upload_cover_image_finish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.wavepublish.AbsCoverUploadTask$mobUploadCover$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("error", Boolean.valueOf(z));
                    creativeMobEvent.appendParam("dur_ms", SystemClock.elapsedRealtime() - j);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
