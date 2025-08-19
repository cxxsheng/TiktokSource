package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveException;
import com.google.common.base.Throwables;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractStickerTracksContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishStage;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748250TGq extends C0T6T {
    public final PublishCallback LJ;
    public final C0TTS LJFF;
    public C0T41 LJI;
    public C0T50 LJII;
    public C0T5N LJIIIIZZ;
    public SynthetiseResult LJIIIZ;
    public final Object LJIIJ;
    public boolean LJIIJJI;

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    @Override // X.C0T6T, X.C0T73
    public void onEvent(AbstractC745520T6d event) {
        SynthetiseResult synthetiseResult;
        PublishTask publishTask;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event);
        if (Intrinsics.areEqual(this.LJIIJ, "PUBLISH")) {
            Object obj = event.LIZ;
            PublishNodeTag publishNodeTag = PublishNodeTag.COMPILE;
            if (obj == publishNodeTag || obj == PublishNodeTag.UPLOAD || obj == PublishNodeTag.CREATE_AWEME || Intrinsics.areEqual(obj, this.LJIIJ)) {
                if (event instanceof C0T6X) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onStart ");
                    sb.append(event.LIZ);
                    sb.append(' ');
                    C03I7.LIZ(StringBuilderCache.release(sb));
                }
                if (event instanceof C0T6V) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onSuccess ");
                    sb2.append(event.LIZ);
                    sb2.append(' ');
                    C03I7.LIZ(StringBuilderCache.release(sb2));
                }
            }
            if (event.LIZ == publishNodeTag && (event instanceof C0T6V)) {
                Object obj2 = ((C0T6V) event).LIZLLL;
                C0T50 c0t50 = null;
                if (obj2 instanceof SynthetiseResult) {
                    synthetiseResult = (SynthetiseResult) obj2;
                } else {
                    synthetiseResult = null;
                }
                this.LJIIIZ = synthetiseResult;
                C0TTS c0tts = this.LJFF;
                if (c0tts != null && (publishTask = c0tts.LJI) != null) {
                    publishTask.getClass();
                }
                PublishCallback publishCallback = this.LJ;
                String stage = PublishStage.COMPILE_SUCCESS.getStage();
                C0TLM c0tlm = new C0TLM(new C0TX3(""));
                C0T50 c0t502 = this.LJII;
                if (c0t502 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
                } else {
                    c0t50 = c0t502;
                }
                publishCallback.onStageUpdate(stage, c0tlm, c0t50.LIZ, this.LJIIIZ);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onCompileSuccess result: ");
                sb3.append(this.LJIIIZ);
                C03I7.LIZ(StringBuilderCache.release(sb3));
            }
        }
    }

    @Override // X.C0T6T
    public final void LIZLLL(Object sourceTag, C0T42 args) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0T41) {
                if (next != null) {
                    this.LJI = (C0T41) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C0T50) {
                            if (next2 != null) {
                                this.LJII = (C0T50) next2;
                                Iterator<T> it3 = args.LIZ.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next3 = it3.next();
                                    if (next3 instanceof C0T5N) {
                                        if (next3 != null) {
                                            this.LJIIIIZZ = (C0T5N) next3;
                                            Iterator<T> it4 = args.LIZ.iterator();
                                            while (true) {
                                                if (!it4.hasNext()) {
                                                    break;
                                                }
                                                Object next4 = it4.next();
                                                if (next4 instanceof C745140T4r) {
                                                    if (next4 != null) {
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
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishModelContainer");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.EditModelContainer");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C748250TGq(C0TTS c0tts, PublishCallback callback, Object netTag) {
        super(netTag, CollectionsKt__CollectionsKt.listOf((Object[]) new PublishNodeTag[]{PublishNodeTag.COMPILE, PublishNodeTag.CREATE_AWEME, PublishNodeTag.UPLOAD}));
        Intrinsics.checkNotNullParameter(netTag, "netTag");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJ = callback;
        this.LJFF = c0tts;
        this.LJIIJ = netTag;
    }

    @Override // X.C0T6T
    public void onOtherEvent(Object sourceTag, C0T5O happenTime, AbstractC745520T6d event) {
        C0TTO c0tto;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof C0T6Y) && !this.LJIIJJI) {
            C0TTS c0tts = this.LJFF;
            C0T50 c0t50 = null;
            if (c0tts != null) {
                c0tto = c0tts.LJ;
            } else {
                c0tto = null;
            }
            if (!(c0tto instanceof C0TTQ)) {
                C2381321I3r.LIZ("AfterCancel TotalFinish");
                PublishCallback publishCallback = this.LJ;
                C519560KJb c519560KJb = C519560KJb.LIZ;
                C0T50 c0t502 = this.LJII;
                if (c0t502 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
                } else {
                    c0t50 = c0t502;
                }
                publishCallback.onFinish(c519560KJb, c0t50.LIZ);
                return;
            }
            C2381321I3r.LIZ("AfterCancel NotFinish");
        }
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
        C0T50 c0t50 = this.LJII;
        C0T5N c0t5n = null;
        if (c0t50 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
            c0t50 = null;
        }
        PublishModel publishModel = c0t50.LIZ;
        C0T5N c0t5n2 = this.LJIIIIZZ;
        if (c0t5n2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
        } else {
            c0t5n = c0t5n2;
        }
        if (c0t5n.LIZ) {
            this.LJIIJJI = true;
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PublishScheduler | PublishFailed: ");
            sb.append(Throwables.getStackTraceAsString(error.getT()));
            C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
            PublishCallback publishCallback = this.LJ;
            String strValueOf = String.valueOf(error.getCode());
            String string = this.LJIIJ.toString();
            String string2 = error.getNodeTag().toString();
            Throwable t2 = error.getT();
            C753890Tay c753890Tay = UploadException.Companion;
            int code = error.getCode();
            c753890Tay.getClass();
            publishCallback.onFinish(new C520050KKy(new C0LC6(strValueOf, string, string2, t2, ArraysKt___ArraysKt.contains(UploadException.USER_NETWORK_BAD_CODES, Integer.valueOf(code)))), publishModel);
        }
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
        PublishModel publishModel;
        CreateAwemeResponse createAwemeResponse;
        Aweme aweme;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        C0T41 c0t41 = this.LJI;
        String publishPreviewAid = null;
        if (c0t41 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editModelContainer");
            c0t41 = null;
        }
        VideoPublishEditModel videoPublishEditModel = c0t41.LIZ;
        C0T50 c0t50 = this.LJII;
        if (c0t50 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
            c0t50 = null;
        }
        PublishModel publishModel2 = c0t50.LIZ;
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZIZ(new XBizEvent.CoreEvent(videoPublishEditModel) { // from class: X.1AOQ
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "creation");
                String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
                super(creationId == null ? "none" : creationId, videoPublishEditModel, XBizEvent.CoreEvent.FromPage.LEGACY_CREATION);
            }
        });
        boolean zIsQuickShareToStoryPublish = videoPublishEditModel.isQuickShareToStoryPublish();
        this.LJIIJJI = true;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.wave.core.Args");
        Iterator<T> it = ((C0T42) obj).LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof CreateBaseAwemeResponse) {
                if (next != null) {
                    CreateBaseAwemeResponse createBaseAwemeResponse = (CreateBaseAwemeResponse) next;
                    if (publishModel2.getPublishType() == 0) {
                        IPublishService iPublishService = C2317371Fga.LJIILLIIL;
                        int videoLength = videoPublishEditModel.getVideoLength();
                        iPublishService.getClass();
                        boolean z2 = createBaseAwemeResponse instanceof CreateAwemeResponse;
                        if (z2 && (aweme2 = ((CreateAwemeResponse) createBaseAwemeResponse).aweme) != null && videoLength > 0) {
                            aweme2.getVideo().setVideoLength(videoLength);
                        }
                        IPublishService iPublishService2 = C2317371Fga.LJIILLIIL;
                        MainBusinessContext mainBusinessContext = videoPublishEditModel.getMainBusinessContext();
                        InteractTrackPage[] interactTrackPageArr = {InteractTrackPage.TRACK_PAGE_EDIT};
                        new LinkedList();
                        InteractStickerTracksContext interactStickerTracksContextLJIIL = C0TMS.LJIIL(mainBusinessContext);
                        if (interactStickerTracksContextLJIIL != null && !interactStickerTracksContextLJIIL.isEmpty(interactTrackPageArr)) {
                            interactStickerTracksContextLJIIL.getStickerStructsByPage(interactTrackPageArr);
                        }
                        iPublishService2.getClass();
                        if (z2 && (aweme = (createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse).aweme) != null && aweme.getInteractStickerStructs() == null) {
                            createAwemeResponse.aweme.setInteractStickerStructs(new ArrayList());
                        }
                        if (!zIsQuickShareToStoryPublish) {
                            createBaseAwemeResponse.setVideoCoverPath(publishModel2.getVideoCoverPath());
                        }
                    }
                    C0TTS c0tts = this.LJFF;
                    if (c0tts != null && (publishModel = c0tts.LIZIZ) != null) {
                        publishPreviewAid = publishModel.getPublishPreviewAid();
                    }
                    createBaseAwemeResponse.publishPreviewAId = publishPreviewAid;
                    this.LJ.onFinish(new C502410JgK(createBaseAwemeResponse), publishModel2);
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse");
    }
}
