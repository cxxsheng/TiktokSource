package X;

import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kbx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525180Kbx {
    public static final C525180Kbx LIZ = new C525180Kbx();

    public static void LIZ(int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i, "count");
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        C1866710yZG.LJFF("rd_media_choose_count", c1849320y7D.builder());
    }

    public static void LIZIZ(final String str, final List list, final boolean z, ImageUploadLogParams imageUploadLogParams, boolean z2, MsgRefInfoWrapper msgRefInfoWrapper, Long l, Function1 function1, Map map, int i) {
        final long jCurrentTimeMillis;
        final ImageUploadLogParams imageUploadLogParams2;
        final Function1 function12 = function1;
        final MsgRefInfoWrapper msgRefInfoWrapper2 = msgRefInfoWrapper;
        final boolean z3 = z2;
        final ImageUploadLogParams imageUploadLogParams3 = imageUploadLogParams;
        final Map map2 = null;
        if ((i & 8) != 0) {
            imageUploadLogParams3 = null;
        }
        if ((i & 16) != 0) {
            z3 = false;
        }
        if ((i & 32) != 0) {
            msgRefInfoWrapper2 = null;
        }
        if ((i & 64) != 0) {
            l = null;
        }
        if ((i & 128) != 0) {
            function12 = null;
        }
        if ((i & 256) == 0) {
            map2 = map;
        }
        Intrinsics.checkNotNullParameter(list, "list");
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (str != null && str.length() != 0 && !list.isEmpty()) {
            if (imageUploadLogParams3 == null) {
                imageUploadLogParams2 = new ImageUploadLogParams("", "", null, null, null, null);
            } else {
                imageUploadLogParams2 = imageUploadLogParams3;
            }
            ImTask.callInBackground("MultiMediaMsgSender_sendMultiMedia", new Callable() { // from class: X.0MM2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    long jCurrentTimeMillis2;
                    List<MediaModel> list2 = list;
                    String str2 = str;
                    boolean z4 = z;
                    boolean z5 = z3;
                    long j = jCurrentTimeMillis;
                    MsgRefInfoWrapper msgRefInfoWrapper3 = msgRefInfoWrapper2;
                    ImageUploadLogParams imageUploadLogParams4 = imageUploadLogParams2;
                    Map<String, String> map3 = map2;
                    ImageUploadLogParams imageUploadLogParams5 = imageUploadLogParams3;
                    int i2 = 0;
                    for (MediaModel mediaModel : list2) {
                        if (mediaModel.isVideo()) {
                            C525180Kbx c525180Kbx = C525180Kbx.LIZ;
                            Long lValueOf = Long.valueOf(j);
                            c525180Kbx.getClass();
                            StoryVideoContent storyVideoContentObtain = StoryVideoContent.Companion.obtain(mediaModel, z4);
                            if (storyVideoContentObtain != null) {
                                VideoParam videoParamLIZ = C0MM3.LIZ(mediaModel, z5);
                                C1744080vNT.LJI(mediaModel, videoParamLIZ, LinkScene.UPLOAD);
                                storyVideoContentObtain.setOnceView(z5);
                                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                                if (lValueOf != null) {
                                    jCurrentTimeMillis2 = lValueOf.longValue();
                                } else {
                                    jCurrentTimeMillis2 = System.currentTimeMillis();
                                }
                                iChatRoomServiceLIZIZ.LLII(str2, storyVideoContentObtain, jCurrentTimeMillis2, msgRefInfoWrapper3, imageUploadLogParams4, videoParamLIZ, map3);
                            }
                        } else {
                            C525180Kbx.LIZ.getClass();
                            PhotoParam photoParamConvertToPhotoParam = mediaModel.convertToPhotoParam(z5);
                            C1744080vNT.LJI(mediaModel, photoParamConvertToPhotoParam, LinkScene.UPLOAD);
                            photoParamConvertToPhotoParam.logParams = imageUploadLogParams5;
                            photoParamConvertToPhotoParam.setOnceView(z5);
                            C1754270vdu.LIZIZ().LJJLIL(str2, CollectionsKt__CollectionsJVMKt.listOf(photoParamConvertToPhotoParam), z4, j, msgRefInfoWrapper3, map3);
                            i2++;
                        }
                    }
                    if ("".length() <= 0 || i2 <= 1) {
                        return "";
                    }
                    String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d5d);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
            }).continueWith((Continuation) new Continuation() { // from class: X.0FYg
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    if (((CharSequence) result).length() > 0) {
                        C1745020vOz.LIZJ(C1740710vI2.LIZJ(), (String) task.getResult(), 12);
                    }
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }
}
