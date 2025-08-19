package X;

import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.autoretry.AutoRetryInfo;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.live.LiveModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4W, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T4W extends C0T5U {
    public InterfaceC744940T3x LIZLLL;
    public C0T5N LJ;
    public C745140T4r LJFF;
    public PublishModel LJI;
    public C0T5O LJII;
    public C0T5O LJIIIIZZ;
    public C0T5O LJIIIZ;

    public C0T4W() {
        super("PUBLISH", (List<? extends Object>) CollectionsKt__CollectionsKt.listOf((Object[]) new PublishNodeTag[]{PublishNodeTag.COMPILE, PublishNodeTag.CREATE_AWEME, PublishNodeTag.UPLOAD}));
    }

    @Override // X.C0T5U
    public void onEvent(AbstractC745520T6d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.LIZ;
        if (obj == PublishNodeTag.UPLOAD) {
            if (event instanceof C0T6X) {
                this.LJII = event.LIZIZ;
                return;
            } else {
                if (!(event instanceof C0T6V)) {
                    return;
                }
                this.LJIIIIZZ = event.LIZIZ;
                return;
            }
        }
        if (obj != PublishNodeTag.CREATE_AWEME || !(event instanceof C0T6V)) {
            return;
        }
        this.LJIIIZ = event.LIZIZ;
    }

    @Override // X.C0T5U
    public final void LIZ(C0T4Y fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Lazy lazy = AutoRetryController.LIZ;
        PublishModel publishModel = this.LJI;
        C0T5N c0t5n = null;
        if (publishModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel = null;
        }
        AutoRetryInfo autoRetryInfoLIZJ = AutoRetryController.LIZJ(publishModel.getCreationId());
        if (autoRetryInfoLIZJ != null) {
            fields.LIZ(autoRetryInfoLIZJ.getCurrentAutoRetriedCount(), "current_auto_retry_count");
        } else {
            fields.LIZLLL("current_auto_retry_count", "0");
        }
        C744980T4b.LJFF(fields);
        InterfaceC744940T3x interfaceC744940T3x = this.LIZLLL;
        if (interfaceC744940T3x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x = null;
        }
        PublishModel publishModel2 = this.LJI;
        if (publishModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel2 = null;
        }
        C745140T4r c745140T4r = this.LJFF;
        if (c745140T4r == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishId");
            c745140T4r = null;
        }
        C0T5N c0t5n2 = this.LJ;
        if (c0t5n2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
        } else {
            c0t5n = c0t5n2;
        }
        C744980T4b.LJ(fields, interfaceC744940T3x, publishModel2, c745140T4r, c0t5n);
    }

    @Override // X.C0T5U
    public final void LIZLLL(C0T4Y fields, Object nodeTag, WaveException error) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(error, "error");
        fields.LJ("network_available", NetUtils.LIZJ(C2268221DjV.LIZIZ()));
    }

    @Override // X.C0T5U
    public final void LJFF(C0T4Y fields, Object nodeTag, C0T42 args) {
        Object next;
        VideoPublishEditModel videoPublishEditModel;
        Object next2;
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            CreationData creationData = null;
            if (!it.hasNext()) {
                break;
            }
            Object next3 = it.next();
            if (next3 instanceof PublishModel) {
                if (next3 != null) {
                    this.LJI = (PublishModel) next3;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next4 = it2.next();
                        if (next4 instanceof C0T5N) {
                            if (next4 != null) {
                                this.LJ = (C0T5N) next4;
                                Iterator<T> it3 = args.LIZ.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next5 = it3.next();
                                    if (next5 instanceof C745140T4r) {
                                        if (next5 != null) {
                                            this.LJFF = (C745140T4r) next5;
                                            Iterator<T> it4 = args.LIZ.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    next = it4.next();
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
                                            Iterator<T> it5 = args.LIZ.iterator();
                                            while (true) {
                                                if (it5.hasNext()) {
                                                    next2 = it5.next();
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
                                            }
                                            this.LIZLLL = new C0TEP(videoPublishEditModel, creationData).LIZIZ(0);
                                            return;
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
        int bitrate;
        int codecType;
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        C0T5O c0t5o = this.LJIIIZ;
        C0T5O c0t5o2 = null;
        if (c0t5o == null) {
            Intrinsics.throwUninitializedPropertyAccessException("awemeEndTime");
            c0t5o = null;
        }
        long j = c0t5o.LIZIZ;
        C0T5N c0t5n = this.LJ;
        if (c0t5n == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
            c0t5n = null;
        }
        long j2 = j - c0t5n.LIZJ;
        Object obj2 = ((LinkedHashMap) this.LIZ).get(PublishNodeTag.COMPILE);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.SynthetiseResult");
        SynthetiseResult synthetiseResult = (SynthetiseResult) obj2;
        Object obj3 = ((LinkedHashMap) this.LIZ).get(PublishNodeTag.UPLOAD);
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.UploadTaskResult");
        C0T4Z c0t4z = (C0T4Z) obj3;
        Object obj4 = ((LinkedHashMap) this.LIZ).get(PublishNodeTag.CREATE_AWEME);
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse");
        CreateBaseAwemeResponse createBaseAwemeResponse = (CreateBaseAwemeResponse) obj4;
        InterfaceC744940T3x interfaceC744940T3x = this.LIZLLL;
        if (interfaceC744940T3x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x = null;
        }
        C744980T4b.LIZJ(fields, interfaceC744940T3x);
        C744980T4b.LIZIZ(fields, synthetiseResult);
        InterfaceC744940T3x interfaceC744940T3x2 = this.LIZLLL;
        if (interfaceC744940T3x2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x2 = null;
        }
        C744980T4b.LIZ(fields, interfaceC744940T3x2);
        InterfaceC744940T3x interfaceC744940T3x3 = this.LIZLLL;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x3 = null;
        }
        C744980T4b.LJI(fields, interfaceC744940T3x3);
        fields.LIZJ(j2, "user_publish_duration_ms");
        InterfaceC744940T3x interfaceC744940T3x4 = this.LIZLLL;
        if (interfaceC744940T3x4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x4 = null;
        }
        fields.LIZIZ(C0T4X.LIZ(interfaceC744940T3x4) / j2, "user_publish_speed_b_ms");
        fields.LIZLLL("group_id", createBaseAwemeResponse.itemAwemeId);
        InterfaceC744940T3x interfaceC744940T3x5 = this.LIZLLL;
        if (interfaceC744940T3x5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x5 = null;
        }
        fields.LIZ(interfaceC744940T3x5.Jp(), "brightness");
        InterfaceC744940T3x interfaceC744940T3x6 = this.LIZLLL;
        if (interfaceC744940T3x6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x6 = null;
        }
        if (!C676810QZw.LIZ(interfaceC744940T3x6.Qq())) {
            InterfaceC744940T3x interfaceC744940T3x7 = this.LIZLLL;
            if (interfaceC744940T3x7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x7 = null;
            }
            fields.LIZLLL("tag_name", interfaceC744940T3x7.Xn());
        }
        InterfaceC744940T3x interfaceC744940T3x8 = this.LIZLLL;
        if (interfaceC744940T3x8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x8 = null;
        }
        if (interfaceC744940T3x8.yr() != null) {
            InterfaceC744940T3x interfaceC744940T3x9 = this.LIZLLL;
            if (interfaceC744940T3x9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x9 = null;
            }
            NearbyModel nearbyModelYr = interfaceC744940T3x9.yr();
            Intrinsics.checkNotNull(nearbyModelYr);
            if (nearbyModelYr.getDouyinNearbyPublishMode() != null) {
                InterfaceC744940T3x interfaceC744940T3x10 = this.LIZLLL;
                if (interfaceC744940T3x10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                    interfaceC744940T3x10 = null;
                }
                NearbyModel nearbyModelYr2 = interfaceC744940T3x10.yr();
                Intrinsics.checkNotNull(nearbyModelYr2);
                Integer douyinNearbyPublishMode = nearbyModelYr2.getDouyinNearbyPublishMode();
                Intrinsics.checkNotNull(douyinNearbyPublishMode);
                fields.LIZ(douyinNearbyPublishMode.intValue(), "local_preference");
            }
        }
        InterfaceC744940T3x interfaceC744940T3x11 = this.LIZLLL;
        if (interfaceC744940T3x11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x11 = null;
        }
        if (interfaceC744940T3x11.Ao() != null) {
            InterfaceC744940T3x interfaceC744940T3x12 = this.LIZLLL;
            if (interfaceC744940T3x12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x12 = null;
            }
            LiveModel liveModelAo = interfaceC744940T3x12.Ao();
            Intrinsics.checkNotNull(liveModelAo);
            fields.LIZLLL("room_id", liveModelAo.getLiveId());
            InterfaceC744940T3x interfaceC744940T3x13 = this.LIZLLL;
            if (interfaceC744940T3x13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x13 = null;
            }
            LiveModel liveModelAo2 = interfaceC744940T3x13.Ao();
            Intrinsics.checkNotNull(liveModelAo2);
            fields.LIZLLL("task_id", C748290TGu.LIZ(liveModelAo2));
        }
        InterfaceC744940T3x interfaceC744940T3x14 = this.LIZLLL;
        if (interfaceC744940T3x14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x14 = null;
        }
        if (interfaceC744940T3x14.Jo() != null) {
            InterfaceC744940T3x interfaceC744940T3x15 = this.LIZLLL;
            if (interfaceC744940T3x15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x15 = null;
            }
            PublishExternalModel publishExternalModelJo = interfaceC744940T3x15.Jo();
            Intrinsics.checkNotNull(publishExternalModelJo);
            fields.LIZ(publishExternalModelJo.getEnterPublishPageCount(), "enter_publish_page_count");
        }
        fields.LIZ(PublishScheduler.getPublishTaskListSize(), "publish_cnt");
        InterfaceC744940T3x interfaceC744940T3x16 = this.LIZLLL;
        if (interfaceC744940T3x16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x16 = null;
        }
        VideoFileInfo videoFileInfoLIZ = C0T4B.LIZ(interfaceC744940T3x16.LJJIII());
        if (videoFileInfoLIZ != null) {
            bitrate = videoFileInfoLIZ.getBitrate();
        } else {
            bitrate = 0;
        }
        fields.LIZ(bitrate, "source_file_bitrate");
        if (videoFileInfoLIZ != null) {
            codecType = videoFileInfoLIZ.getCodecType();
        } else {
            codecType = -1;
        }
        fields.LIZ(codecType, "source_file_codec_type");
        C0T5O c0t5o3 = this.LJIIIIZZ;
        if (c0t5o3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadEndTime");
            c0t5o3 = null;
        }
        long j3 = c0t5o3.LIZIZ;
        C0T5O c0t5o4 = this.LJII;
        if (c0t5o4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadStartTime");
        } else {
            c0t5o2 = c0t5o4;
        }
        long j4 = j3 - c0t5o2.LIZIZ;
        C0T4S c0t4s = c0t4z.LIZIZ;
        fields.LIZJ((j4 - c0t4s.LIZ) - c0t4s.LIZIZ, "upload_pure_duration_ms");
        fields.LIZJ(synthetiseResult.getSyntheticEndMs() - synthetiseResult.getSyntheticStartMs(), "synthetic_dur_ms");
        fields.LIZJ(synthetiseResult.getBeforeCompileMs() - synthetiseResult.getSyntheticStartMs(), "before_compile_cost_ms");
        fields.LIZJ(c0t4z.LIZIZ.LIZIZ, "upload_wait_time_ms");
    }
}
