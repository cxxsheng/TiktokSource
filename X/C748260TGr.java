package X;

import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractStickerTracksContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TGr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748260TGr extends C0T6T {
    public final Object LJ;
    public final C0TTS LJFF;
    public final PublishCallback LJI;
    public C0T50 LJII;
    public C744950T3y LJIIIIZZ;
    public C0T5N LJIIIZ;
    public boolean LJIIJ;

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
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
            if (next instanceof C745140T4r) {
                if (next != null) {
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
                                    if (next3 instanceof C744950T3y) {
                                        if (next3 != null) {
                                            this.LJIIIIZZ = (C744950T3y) next3;
                                            Iterator<T> it4 = args.LIZ.iterator();
                                            while (true) {
                                                if (!it4.hasNext()) {
                                                    break;
                                                }
                                                Object next4 = it4.next();
                                                if (next4 instanceof C0T5N) {
                                                    if (next4 != null) {
                                                        this.LJIIIZ = (C0T5N) next4;
                                                        return;
                                                    }
                                                }
                                            }
                                            throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.ClickPublishWaiter");
                                        }
                                    }
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.CreationDataContainer");
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishModelContainer");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishId");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C748260TGr(C0TTS record, PublishCallback publishCallback, Object netTag) {
        super(null, netTag, 2);
        Intrinsics.checkNotNullParameter(netTag, "netTag");
        Intrinsics.checkNotNullParameter(record, "record");
        this.LJ = netTag;
        this.LJFF = record;
        this.LJI = publishCallback;
    }

    @Override // X.C0T6T
    public void onOtherEvent(Object sourceTag, C0T5O happenTime, AbstractC745520T6d event) {
        PublishCallback publishCallback;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof C0T6Y) && !this.LJIIJ && !(this.LJFF.LJ instanceof C0TTQ) && (publishCallback = this.LJI) != null) {
            C519560KJb c519560KJb = C519560KJb.LIZ;
            C0T50 c0t50 = this.LJII;
            if (c0t50 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
                c0t50 = null;
            }
            publishCallback.onFinish(c519560KJb, c0t50.LIZ);
        }
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
        C0T5N c0t5n = this.LJIIIZ;
        C0T50 c0t50 = null;
        if (c0t5n == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
            c0t5n = null;
        }
        if (c0t5n.LIZ) {
            this.LJIIJ = true;
            PublishCallback publishCallback = this.LJI;
            if (publishCallback != null) {
                String strValueOf = String.valueOf(error.getCode());
                String string = this.LJ.toString();
                String string2 = error.getNodeTag().toString();
                Throwable t2 = error.getT();
                C753890Tay c753890Tay = UploadException.Companion;
                int code = error.getCode();
                c753890Tay.getClass();
                C520050KKy c520050KKy = new C520050KKy(new C0LC6(strValueOf, string, string2, t2, ArraysKt___ArraysKt.contains(UploadException.USER_NETWORK_BAD_CODES, Integer.valueOf(code))));
                C0T50 c0t502 = this.LJII;
                if (c0t502 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
                } else {
                    c0t50 = c0t502;
                }
                publishCallback.onFinish(c520050KKy, c0t50.LIZ);
            }
        }
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
        String aid;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        this.LJIIJ = true;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.wave.core.Args");
        Iterator<T> it = ((C0T42) obj).LIZ.iterator();
        while (true) {
            C0T50 c0t50 = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof CreateAwemeResponse) {
                if (next != null) {
                    CreateAwemeResponse createAwemeResponse = (CreateAwemeResponse) next;
                    C2268221DjV.LIZ().LJIJ();
                    CreationXBizServiceImpl creationXBizServiceImpl = CreationXBizServiceImpl.LIZ;
                    Aweme aweme = createAwemeResponse.aweme;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    C744950T3y c744950T3y = this.LJIIIIZZ;
                    if (c744950T3y == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("creationDataContainer");
                        c744950T3y = null;
                    }
                    creationXBizServiceImpl.LIZIZ(new C1AOR(c744950T3y.LIZ, aid));
                    C0T50 c0t502 = this.LJII;
                    if (c0t502 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
                        c0t502 = null;
                    }
                    PublishModel publishModel = c0t502.LIZ;
                    C744950T3y c744950T3y2 = this.LJIIIIZZ;
                    if (c744950T3y2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("creationDataContainer");
                        c744950T3y2 = null;
                    }
                    CreationData creationData = c744950T3y2.LIZ;
                    if (CreationReviewerExtKt.g(creationData)) {
                        if (!CreationReviewerExtKt.LLIILII(creationData)) {
                            IPublishService iPublishService = C2317371Fga.LJIILLIIL;
                            int iK0 = CreationReviewerExtKt.K0(creationData);
                            iPublishService.getClass();
                            Aweme aweme2 = createAwemeResponse.aweme;
                            if (aweme2 != null && iK0 > 0) {
                                aweme2.getVideo().setVideoLength(iK0);
                            }
                        }
                        IPublishService iPublishService2 = C2317371Fga.LJIILLIIL;
                        MainBusinessContext mainBusinessContext = creationData.getMainBusinessContext();
                        InteractTrackPage[] interactTrackPageArr = {InteractTrackPage.TRACK_PAGE_EDIT};
                        new LinkedList();
                        InteractStickerTracksContext interactStickerTracksContextLJIIL = C0TMS.LJIIL(mainBusinessContext);
                        if (interactStickerTracksContextLJIIL != null && !interactStickerTracksContextLJIIL.isEmpty(interactTrackPageArr)) {
                            interactStickerTracksContextLJIIL.getStickerStructsByPage(interactTrackPageArr);
                        }
                        iPublishService2.getClass();
                        Aweme aweme3 = createAwemeResponse.aweme;
                        if (aweme3 != null && aweme3.getInteractStickerStructs() == null) {
                            createAwemeResponse.aweme.setInteractStickerStructs(new ArrayList());
                        }
                        createAwemeResponse.setVideoCoverPath(publishModel.getVideoCoverPath());
                    }
                    PublishCallback publishCallback = this.LJI;
                    if (publishCallback != null) {
                        C502410JgK c502410JgK = new C502410JgK(createAwemeResponse);
                        C0T50 c0t503 = this.LJII;
                        if (c0t503 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
                        } else {
                            c0t50 = c0t503;
                        }
                        publishCallback.onFinish(c502410JgK, c0t50.LIZ);
                        return;
                    }
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse");
    }
}
