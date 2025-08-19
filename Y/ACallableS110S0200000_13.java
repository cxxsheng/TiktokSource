package Y;

import X.C0M6C;
import X.C0M7I;
import X.C0M7K;
import X.C0ME3;
import X.C0MPN;
import X.C0SDR;
import X.C1041510d6I;
import X.C1053000dOp;
import X.C1723450uqC;
import X.C1736770vBg;
import X.C1748520vUd;
import X.C1848800y6N;
import X.C1853250yDY;
import X.C412050Fyy;
import X.C552300Leb;
import X.C558350LoM;
import X.C558360LoN;
import X.C559630LqQ;
import X.C566920M5f;
import X.C569140MDt;
import X.C721470SBq;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import bolts.TaskCompletionSource;
import bytedance.util.DtfsUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.event.monitor.C2CacheAction;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonDiskCacheComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.monitor.C2FeedMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemViewHolder;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ExtentionsKt;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperImageHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.ImageSaveHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ACallableS110S0200000_13 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS110S0200000_13 aCallableS110S0200000_13) {
        C2FeedMonitor.LJIIJ((C2FeedMonitor) aCallableS110S0200000_13.l0, (Function0) aCallableS110S0200000_13.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS110S0200000_13 aCallableS110S0200000_13) {
        WallpaperImageHelper.LIZLLL((PhotoParam) aCallableS110S0200000_13.l0, (C558360LoN) aCallableS110S0200000_13.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS110S0200000_13 aCallableS110S0200000_13) {
        ((C2FeedCommonCacheManager) aCallableS110S0200000_13.l0).LJIIJJI((Function1) aCallableS110S0200000_13.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS110S0200000_13 aCallableS110S0200000_13) {
        WallpaperImageHelper.LIZJ((PhotoParam) aCallableS110S0200000_13.l0, (C558350LoM) aCallableS110S0200000_13.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS110S0200000_13 aCallableS110S0200000_13) {
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "preCopy start", null);
        MediaHelper.INSTANCE.getAvailableUploadPath(aCallableS110S0200000_13.l0, 8);
        ((Function0) aCallableS110S0200000_13.l1).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS110S0200000_13 aCallableS110S0200000_13) {
        List<IMUser> list = (List) aCallableS110S0200000_13.l0;
        UserRequestParam.Scene scene = (UserRequestParam.Scene) aCallableS110S0200000_13.l1;
        for (IMUser iMUser : list) {
            EventBusWrapper.post(new C1853250yDY(scene, iMUser, iMUser.getUid(), iMUser.getSecUid()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$17(ACallableS110S0200000_13 aCallableS110S0200000_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchList() cachePostList other thread: ");
        sb.append(ThreadMethodProxy.currentThread());
        PandaLog.LIZLLL("PostAwemeModel", StringBuilderCache.release(sb));
        PostAwemeModel postAwemeModel = (PostAwemeModel) aCallableS110S0200000_13.l0;
        postAwemeModel.LJJJJ((FeedItemList) ((Ref.ObjectRef) aCallableS110S0200000_13.l1).element, postAwemeModel.e);
        PandaLog.LIZLLL("PostAwemeModel", "fetchList() cachePostList other thread end");
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS110S0200000_13 aCallableS110S0200000_13) {
        Message currentMessage = ((SystemCellUI) aCallableS110S0200000_13.l0).getCurrentMessage();
        if (currentMessage != null) {
            currentMessage.setContent(GsonUtil.LJIIJJI((SystemContent) aCallableS110S0200000_13.l1));
            UpdateMessageParam.LJIIIIZZ.getClass();
            C1736770vBg.LJJIFFI(currentMessage, UpdateMessageParam.LJIIJ);
            return currentMessage;
        }
        return null;
    }

    public static final Object call$4(ACallableS110S0200000_13 aCallableS110S0200000_13) {
        Message message;
        T t2 = ((SystemViewHolder) aCallableS110S0200000_13.l0).v2;
        if (t2 != 0 && (message = t2.LIZ) != null) {
            message.setContent(GsonUtil.LJIIJJI((SystemContent) aCallableS110S0200000_13.l1));
            UpdateMessageParam.LJIIIIZZ.getClass();
            C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJ);
            return message;
        }
        return null;
    }

    public static final Object call$5(ACallableS110S0200000_13 aCallableS110S0200000_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadFastAlbumView start cacheCnt ");
        sb.append(((C0M6C) aCallableS110S0200000_13.l0).a);
        sb.append(' ');
        ((C0M6C) aCallableS110S0200000_13.l0).getClass();
        sb.append("Fast_Album_Item_Nita_View");
        C566920M5f.LIZ(StringBuilderCache.release(sb));
        Nita nita = Nita.INSTANCE;
        ((C0M6C) aCallableS110S0200000_13.l0).getClass();
        nita.preCreateView("Fast_Album_Item_Nita_View", 1, ExtentionsKt.LIZLLL((Activity) aCallableS110S0200000_13.l1));
        return nita;
    }

    public static final Object call$12(ACallableS110S0200000_13 aCallableS110S0200000_13) {
        MediaModel mediaModel = (MediaModel) aCallableS110S0200000_13.l0;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aCallableS110S0200000_13.l1;
        if (!mediaModel.isVideo() && !mediaModel.isImage()) {
            MediaHelper.INSTANCE.getClass();
            String strLJ = MediaHelper.LJ(mediaModel);
            if (strLJ != null && strLJ.length() != 0) {
                taskCompletionSource.trySetResult(Boolean.TRUE);
            } else {
                CrashlyticsWrapper.log("MediaLegalityCheck checkInternal filePath invalid");
                taskCompletionSource.trySetResult(Boolean.FALSE);
            }
        } else {
            MediaHelper.LIZ(MediaHelper.INSTANCE, mediaModel, true, false, new ALambdaS486S0200000_13(mediaModel, (MediaModel) new ALambdaS897S0100000_13(taskCompletionSource, (TaskCompletionSource<IMUser>) 522), (Function1<? super MediaModel, Unit>) 103), 4);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS110S0200000_13 aCallableS110S0200000_13) {
        boolean zIsGroupChat;
        List<String> listLJFF = C1748520vUd.LJFF((IMContact[]) ((List) aCallableS110S0200000_13.l0).toArray(new IMContact[0]));
        C0MPN c0mpn = (C0MPN) aCallableS110S0200000_13.l1;
        ArrayList arrayList = (ArrayList) listLJFF;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII((String) it.next());
            boolean z = c0mpn.l;
            if (conversationLJII != null) {
                zIsGroupChat = conversationLJII.isGroupChat();
            } else {
                zIsGroupChat = false;
            }
            C1848800y6N.LJJLIIIJJIZ(c0mpn.f.getStringExtra("im_entrance"), c0mpn.f.getStringExtra("content_source"), c0mpn.f.getStringExtra("shoot_way"), z, c0mpn.f.getStringExtra("content_type"), zIsGroupChat);
        }
        RelationPanelData relationPanelData = new RelationPanelData();
        relationPanelData.setShareStatus(1);
        relationPanelData.getExtra().putStringArray("conversation_ids", (String[]) arrayList.toArray(new String[0]));
        return relationPanelData;
    }

    public static final Object call$6(ACallableS110S0200000_13 aCallableS110S0200000_13) {
        for (final MediaModel mediaModel : (List) aCallableS110S0200000_13.l0) {
            if (mediaModel.getEdited()) {
                C0M7K c0m7k = new C0M7K() { // from class: X.0M7O
                    @Override // X.C0M7K
                    public final String getMimeType() {
                        return mediaModel.getMimeType();
                    }

                    @Override // X.C0M7K
                    public final String getPath() {
                        return MediaHelper.INSTANCE.getAvailableUploadPath(mediaModel, 64);
                    }

                    @Override // X.C0M7K
                    public final Boolean isVideo() {
                        return Boolean.valueOf(mediaModel.isVideo());
                    }

                    @Override // X.C0M7K
                    public final /* bridge */ /* synthetic */ void LIZ(Boolean bool) {
                        bool.booleanValue();
                    }
                };
                try {
                    if (!RomUtils.isHuaweiRom() && DtfsUtils.isAndroidQOrLater()) {
                        IMLog.i("mango/share", "download save");
                        ImageSaveHelper.LJIIIIZZ(c0m7k);
                    } else {
                        IMLog.i("mango/share", "download save2");
                        C0M7I.LJIIIIZZ((Activity) aCallableS110S0200000_13.l1, c0m7k);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.edi.h.IMEditMediaHelper$saveEditMediaToAlbum$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    IMLog.i("mango/share", "download save3");
                    C559630LqQ.LJI(th, false, false, 14);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS110S0200000_13 aCallableS110S0200000_13) {
        try {
            if (!RomUtils.isHuaweiRom() && DtfsUtils.isAndroidQOrLater()) {
                IMLog.i("ImageSaveHelper", "saveEditMediaToAlbum2 > Q");
                ((C0M7K) aCallableS110S0200000_13.l0).LIZ(Boolean.valueOf(ImageSaveHelper.LJIIIIZZ((C0M7K) aCallableS110S0200000_13.l0)));
            } else {
                IMLog.i("ImageSaveHelper", "saveEditMediaToAlbum2 < Q");
                C0M7I.LJIIIIZZ((Activity) aCallableS110S0200000_13.l1, (C0M7K) aCallableS110S0200000_13.l0);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.edi.h.IMEditMediaHelper$saveEditMediaToAlbum2$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveEditMediaToAlbum2 error ");
            sb.append(th);
            IMLog.i("ImageSaveHelper", StringBuilderCache.release(sb));
            C559630LqQ.LJI(th, false, false, 14);
            ((C0M7K) aCallableS110S0200000_13.l0).LIZ(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0011 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$13(Y.ACallableS110S0200000_13 r14) {
        /*
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.lang.Object r0 = r14.l0
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r10 = r14.l1
            java.util.List r10 = (java.util.List) r10
            java.util.Iterator r14 = r0.iterator()
        L11:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto Lcf
            java.lang.Object r9 = r14.next()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r7 = "IMShareMediaHelper"
            int r0 = r9.length()     // Catch: java.lang.Throwable -> L9e
            r13 = 1
            r11 = 0
            if (r0 != 0) goto L29
            r0 = 1
            goto L2a
        L29:
            r0 = 0
        L2a:
            if (r0 == 0) goto L41
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L9e
            java.lang.String r0 = "invalid params, absolutePath: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L9e
            r1.append(r9)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L9e
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r7, r0)     // Catch: java.lang.Throwable -> L9e
            goto Lc2
        L41:
            android.media.MediaMetadataRetriever r12 = new android.media.MediaMetadataRetriever     // Catch: java.lang.Throwable -> L9e
            r12.<init>()     // Catch: java.lang.Throwable -> L9e
            r12.setDataSource(r9)     // Catch: java.lang.Throwable -> L9e
            com.ss.android.ugc.aweme.im.service.model.MediaModel r6 = new com.ss.android.ugc.aweme.im.service.model.MediaModel     // Catch: java.lang.Throwable -> L9e
            double r4 = java.lang.Math.random()     // Catch: java.lang.Throwable -> L9e
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            double r0 = (double) r2     // Catch: java.lang.Throwable -> L9e
            double r4 = r4 * r0
            long r0 = (long) r4     // Catch: java.lang.Throwable -> L9e
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L9e
            r6.setType(r13)     // Catch: java.lang.Throwable -> L9e
            r6.setFilePath(r9)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r0 = r6.getFilePath()     // Catch: java.lang.Throwable -> L9e
            r6.setThumbnail(r0)     // Catch: java.lang.Throwable -> L9e
            r0 = 12
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(r12, r0)     // Catch: java.lang.Throwable -> L9e
            r6.setMimeType(r0)     // Catch: java.lang.Throwable -> L9e
            r0 = 9
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(r12, r0)     // Catch: java.lang.Throwable -> L9e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L9e
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Throwable -> L9e
            r6.setDuration(r0)     // Catch: java.lang.Throwable -> L9e
            com.ss.android.ugc.aweme.im.sdk.media.utils.MediaLegalityCheckHelper.LIZLLL(r6, r11)     // Catch: java.lang.Throwable -> L9e
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L9e
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L9e
            long r0 = r2.length()     // Catch: java.lang.Throwable -> L9e
            r6.setFileSize(r0)     // Catch: java.lang.Throwable -> L9e
            long r0 = r2.lastModified()     // Catch: java.lang.Throwable -> L9e
            r6.setDate(r0)     // Catch: java.lang.Throwable -> L9e
            long r0 = r6.getDate()     // Catch: java.lang.Throwable -> L9e
            r6.setDateModify(r0)     // Catch: java.lang.Throwable -> L9e
            goto Lc3
        L9e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.sha.h.ims27"
            java.lang.String r2 = "lovi"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "loadVideo error: "
            r1.append(r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r7, r0)
        Lc2:
            r6 = 0
        Lc3:
            if (r6 == 0) goto L11
            r8.add(r6)
            com.ss.android.ugc.aweme.im.service.security.LinkScene r0 = com.ss.android.ugc.aweme.im.service.security.LinkScene.OUT_SHARE
            X.C1744080vNT.LIZIZ(r9, r10, r0)
            goto L11
        Lcf:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS110S0200000_13.call$13(Y.ACallableS110S0200000_13):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$2(ACallableS110S0200000_13 aCallableS110S0200000_13) {
        String str = (String) ((Ref.ObjectRef) aCallableS110S0200000_13.l0).element;
        Context context = ((C1041510d6I) aCallableS110S0200000_13.l1).LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null && str.length() != 0) {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
            File file = new File(str);
            File file2 = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, file.getName());
            if (!file2.exists()) {
                try {
                    FilesKt.copyTo$default(file, file2, false, 0, 6, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.h.uri1", "copimtsan", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CommentImagePublish#copyImageToSandbox error, sourceFilePath:  ");
                    sb.append(str);
                    sb.append(", exception: ");
                    sb.append(Log.getStackTraceString(e));
                    C1053000dOp.LJI(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("path:");
                    sb2.append(str);
                    sb2.append(", ");
                    sb2.append(Log.getStackTraceString(e));
                    Ensure.ensureNotReachHere(e, StringBuilderCache.release(sb2));
                }
            }
        } else {
            C1053000dOp.LJI("CommentImagePublish#copyImageToSandbox error: sourceFilePath NullOrEmpty()");
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS110S0200000_13 aCallableS110S0200000_13) throws JSONException {
        C2CacheAction c2CacheAction;
        List<? extends Aweme> list = ((CommonDiskCacheComponent) aCallableS110S0200000_13.l0).i;
        CommonDiskCacheComponent commonDiskCacheComponent = (CommonDiskCacheComponent) aCallableS110S0200000_13.l0;
        for (Aweme aweme : list) {
            try {
                String str = aweme.extraInfo;
                if (str == null || StringsKt__StringsKt.isBlank(str)) {
                    aweme.extraInfo = "{}";
                }
                String str2 = aweme.extraInfo;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                if (str2 != null) {
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    if (iRequestIdServiceLJ != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(aweme.getAid());
                        sb.append(commonDiskCacheComponent.LJIILIIL().getScene().getValue());
                        C412050Fyy c412050FyyLIZLLL = iRequestIdServiceLJ.LIZLLL(StringBuilderCache.release(sb));
                        if (c412050FyyLIZLLL != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = c412050FyyLIZLLL.LIZ;
                        }
                    }
                    JSONObject jSONObject = new JSONObject(str2);
                    if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = aweme.getRequestId();
                    }
                    jSONObject.put("request_id", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    jSONObject.put("response_time", C552300Leb.LIZIZ(aweme));
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
                aweme.extraInfo = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.com3.pe.CommonDiskCacheComponent$storeCacheValue$4", "cal", "org/json/JSONException", ProfileManager.VERSION);
                Ensure.ensureNotReachHere(e);
            }
        }
        ((List) aCallableS110S0200000_13.l1).size();
        List list2 = (List) aCallableS110S0200000_13.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Aweme) it.next()).getDesc());
        }
        C2FeedCommonCacheManager c2FeedCommonCacheManager = (C2FeedCommonCacheManager) ((CommonDiskCacheComponent) aCallableS110S0200000_13.l0).c.getValue();
        FeedItemList feedItemList = new FeedItemList();
        feedItemList.setItems(CollectionsKt___CollectionsKt.toMutableList((Collection) aCallableS110S0200000_13.l1));
        int iLJJIIZI = ((CommonDiskCacheComponent) aCallableS110S0200000_13.l0).LJJIIZI();
        KProperty<Object>[] kPropertyArr = C2FeedCommonCacheManager.LJIIJ;
        if (c2FeedCommonCacheManager.LJIILJJIL(iLJJIIZI, feedItemList, false)) {
            c2CacheAction = C2CacheAction.STORE_CACHE_SUCCESS;
        } else {
            c2CacheAction = C2CacheAction.STORE_CACHE_FAIL;
        }
        C0ME3 c0me3LJIILIIL = ((CommonDiskCacheComponent) aCallableS110S0200000_13.l0).LJIILIIL();
        CommonDiskCacheComponent commonDiskCacheComponent2 = (CommonDiskCacheComponent) aCallableS110S0200000_13.l0;
        c0me3LJIILIIL.M70(new C569140MDt(commonDiskCacheComponent2.g, c2CacheAction, null, null, Boolean.valueOf(((C2FeedCommonCacheManager) commonDiskCacheComponent2.c.getValue()).LJII), null, 92), IDispatcher.EventType.NONE);
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS110S0200000_13 aCallableS110S0200000_13) throws Throwable {
        FileOutputStream fileOutputStream;
        String originFilePathBeforeCheck = ((ImageEditBean) aCallableS110S0200000_13.l0).getOriginalImageInfo().getOriginFilePathBeforeCheck();
        String nameWithoutExtension = FilesKt__UtilsKt.getNameWithoutExtension(new File(originFilePathBeforeCheck));
        C0SDR c0sdr = C0SDR.LIZ;
        VideoPublishEditModel videoPublishEditModel = ((C721470SBq) aCallableS110S0200000_13.l1).j;
        FileOutputStream fileOutputStream2 = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
            videoPublishEditModel = null;
        }
        String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
        Intrinsics.checkNotNull(originFilePathBeforeCheck);
        File fileLIZLLL = C0SDR.LIZLLL(creationId, nameWithoutExtension, originFilePathBeforeCheck, "jpg");
        C721470SBq c721470SBq = (C721470SBq) aCallableS110S0200000_13.l1;
        Bitmap bitmap = ((ImageEditBean) aCallableS110S0200000_13.l0).getPreviewInfo().getTempBmp();
        Intrinsics.checkNotNull(bitmap);
        String parent = fileLIZLLL.getParent();
        String name = fileLIZLLL.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Bitmap.CompressFormat format = Bitmap.CompressFormat.JPEG;
        c721470SBq.getClass();
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(format, "format");
        if (Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
            File file = new File(parent);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file + '/' + name);
            if (!file2.exists()) {
                try {
                    file2.createNewFile();
                    try {
                        try {
                            try {
                                fileOutputStream = new FileOutputStream(file2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri2.ima10", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pri2.ima10", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
                }
                try {
                    bitmap.compress(format, 100, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                } catch (Exception e4) {
                    e = e4;
                    fileOutputStream2 = fileOutputStream;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri2.ima10", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
                    Intrinsics.checkNotNull(fileOutputStream2);
                    fileOutputStream2.close();
                    ((ImageEditBean) aCallableS110S0200000_13.l0).getPreviewInfo().setPreviewPath(fileLIZLLL.getAbsolutePath());
                    Lighten.LIZ().LIZLLL(Uri.fromFile(new File(((ImageEditBean) aCallableS110S0200000_13.l0).getPreviewInfo().getPreviewPath())));
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        Intrinsics.checkNotNull(fileOutputStream);
                        fileOutputStream.close();
                        throw th;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.pri2.ima10", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
                        throw th;
                    }
                }
            } else {
                fileOutputStream = new FileOutputStream(file2);
                bitmap.compress(format, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
            }
        }
        ((ImageEditBean) aCallableS110S0200000_13.l0).getPreviewInfo().setPreviewPath(fileLIZLLL.getAbsolutePath());
        Lighten.LIZ().LIZLLL(Uri.fromFile(new File(((ImageEditBean) aCallableS110S0200000_13.l0).getPreviewInfo().getPreviewPath())));
        return Unit.INSTANCE;
    }

    public ACallableS110S0200000_13(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
