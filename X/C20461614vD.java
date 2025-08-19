package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.GameShareInviteResponse;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14vD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20461614vD {
    public static final LruCache<Long, C19518611Hx> LIZ = new LruCache<>(50);

    public static void LIZIZ(Long l, boolean z) {
        long jCurrentTimeMillis;
        if (l != null) {
            l.longValue();
            C19518611Hx c19518611Hx = LIZ.get(l);
            if (c19518611Hx != null) {
                c19518611Hx.LIZJ = false;
                if (z) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                } else {
                    jCurrentTimeMillis = 0;
                }
                c19518611Hx.LIZLLL = jCurrentTimeMillis;
            }
        }
    }

    public static void LIZ(final Long l, String str, Long l2, String str2, Context context, int i, boolean z, String str3) {
        if (l != null && str != null && str.length() != 0) {
            LruCache<Long, C19518611Hx> lruCache = LIZ;
            C19518611Hx c19518611Hx = lruCache.get(l);
            if (c19518611Hx == null) {
                lruCache.put(l, new C19518611Hx(str2, str));
            } else if (!c19518611Hx.LIZJ && System.currentTimeMillis() - c19518611Hx.LIZLLL > i) {
                c19518611Hx.LIZJ = true;
                c19518611Hx.LIZLLL = 0L;
            } else {
                return;
            }
            if (!z || context == null || ToolUtils.isInstalledApp(context, str3)) {
                if (l2 != null && l != null) {
                    List listListOf = CollectionsKt__CollectionsJVMKt.listOf(l);
                    long jLongValue = l2.longValue();
                    ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[");
                    sb.append(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, listListOf));
                    sb.append("]");
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("{\"message_id_list\":");
                    sb2.append(strRelease);
                    sb2.append("}");
                    ChatRoomApiUtil.LIZ.getGameShareInviteCardInfo(jLongValue, StringBuilderCache.release(sb2)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<GameShareInviteResponse>() { // from class: X.1AZS
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                            IMLog iMLog = IMLog.LIZ;
                            LruCache<Long, C19518611Hx> lruCache2 = C20461614vD.LIZ;
                            C20461614vD.LIZIZ(l, true);
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                            IMLog iMLog = IMLog.LIZ;
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("getRoomStatus e=");
                            sb3.append(e.getMessage());
                            IMLog.LIZJ(StringBuilderCache.release(sb3));
                            LruCache<Long, C19518611Hx> lruCache2 = C20461614vD.LIZ;
                            C20461614vD.LIZIZ(l, false);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.reactivex.Observer
                        public final void onNext(GameShareInviteResponse gameShareInviteResponse) {
                            Map<Long, C1AZT> mapLIZ;
                            Message messageLJII;
                            GameShareInviteResponse rsp = gameShareInviteResponse;
                            Intrinsics.checkNotNullParameter(rsp, "rsp");
                            C408460FtB c408460FtBLJJLIIIJLJLI = rsp.LJJLIIIJLJLI();
                            if (c408460FtBLJJLIIIJLJLI != null && (mapLIZ = c408460FtBLJJLIIIJLJLI.LIZ()) != null) {
                                LruCache<Long, C19518611Hx> lruCache2 = C20461614vD.LIZ;
                                Iterator<T> it = mapLIZ.entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    Object key = entry.getKey();
                                    if (key != null) {
                                        LruCache<Long, C19518611Hx> lruCache3 = C20461614vD.LIZ;
                                        C19518611Hx c19518611Hx2 = (C19518611Hx) lruCache3.get(key);
                                        if (c19518611Hx2 != null && c19518611Hx2.LIZIZ != null && (messageLJII = C1745320vPT.LIZ().LJII(((C19518611Hx) lruCache3.get(key)).LIZ, ((C19518611Hx) lruCache3.get(key)).LIZIZ)) != null) {
                                            Object contentObj = messageLJII.getContentObj();
                                            if (contentObj == null) {
                                                contentObj = C1754270vdu.LIZIZ().LJLIL(messageLJII, true);
                                            }
                                            if (!(contentObj instanceof IMGameShareInviteContent)) {
                                                contentObj = null;
                                            }
                                            IMGameShareInviteContent iMGameShareInviteContent = (IMGameShareInviteContent) contentObj;
                                            if (iMGameShareInviteContent != null && !Intrinsics.areEqual(iMGameShareInviteContent.getDetailString(), ((C1AZT) entry.getValue()).LIZ())) {
                                                int roomStatus = iMGameShareInviteContent.getRoomStatus();
                                                Integer numLIZIZ = ((C1AZT) entry.getValue()).LIZIZ();
                                                if (numLIZIZ == null || roomStatus != numLIZIZ.intValue()) {
                                                    String strLIZ = ((C1AZT) entry.getValue()).LIZ();
                                                    Integer numLIZIZ2 = ((C1AZT) entry.getValue()).LIZIZ();
                                                    String strLIZJ = ((C1AZT) entry.getValue()).LIZJ();
                                                    if (messageLJII != null && strLIZ != null && strLIZ.length() != 0 && numLIZIZ2 != null) {
                                                        iMGameShareInviteContent.setDetailString(strLIZ);
                                                        iMGameShareInviteContent.setRoomStatus(numLIZIZ2.intValue());
                                                        try {
                                                            messageLJII.setContent(GsonUtil.LJIIJJI(iMGameShareInviteContent));
                                                            messageLJII.addLocalExt("l:game_toast_info", strLIZJ);
                                                            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                                                            UpdateMessageParam.LJIIIIZZ.getClass();
                                                            UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                                                            builder.LIZJ = true;
                                                            builder.LIZLLL = true;
                                                            messageOperatorImplLIZ.LJIILIIL(messageLJII, null, builder.LIZ());
                                                        } catch (Exception e) {
                                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gam.gam97", "udat", "java/lang/Exception", ProfileManager.VERSION);
                                                            IMLog.LIZJ("GsonUtil parse failed");
                                                        }
                                                    } else {
                                                        IMLog iMLog = IMLog.LIZ;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    });
                    return;
                }
                IMLog iMLog = IMLog.LIZ;
            }
        }
    }
}
