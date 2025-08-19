package X;

import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMCloudGameInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteV2Content;
import com.ss.android.ugc.aweme.im.sdk.game.IMGameApi;
import com.ss.android.ugc.aweme.im.sdk.game.model.IMGameRoomInfo;
import com.ss.android.ugc.aweme.im.sdk.game.model.IMGameRoomReqBody;
import com.ss.android.ugc.aweme.im.sdk.game.model.IMGameRoomStatusRsp;
import com.ss.android.ugc.aweme.im.sdk.game.model.IMGameRoomStatusRspV2;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B0S, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B0S {
    public static final C1B0S LIZ = new C1B0S();
    public static final ConcurrentHashMap<String, C961630b1S> LIZIZ = new ConcurrentHashMap<>();

    static {
        new ArrayList();
    }

    public static void LJFF(String str, boolean z) {
        C961630b1S c961630b1S;
        long jCurrentTimeMillis;
        if (str != null && str.length() != 0 && (c961630b1S = LIZIZ.get(str)) != null) {
            c961630b1S.LIZ = false;
            if (z) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            c961630b1S.LIZIZ = jCurrentTimeMillis;
        }
    }

    public static void LIZLLL(final String str, final String str2, String str3) {
        if (str3 != null) {
            IMGameApi iMGameApi = C166V.LIZ;
            Observable<IMGameRoomStatusRspV2> roomStatusV2 = C166V.LIZ.getRoomStatusV2(str3);
            Intrinsics.checkNotNullExpressionValue(roomStatusV2, "getRoomStatusV2(...)");
            Observable<IMGameRoomStatusRspV2> observableSubscribeOn = roomStatusV2.subscribeOn(ImThreadManager.LIZLLL());
            if (observableSubscribeOn != null) {
                observableSubscribeOn.subscribe(new Observer<IMGameRoomStatusRspV2>() { // from class: X.1B0Q
                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                        C1B0S c1b0s = C1B0S.LIZ;
                        String str4 = str2;
                        c1b0s.getClass();
                        C1B0S.LJFF(str4, true);
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getRoomStatus e=");
                        sb.append(e.getMessage());
                        IMLog.e("IMGameManager", StringBuilderCache.release(sb));
                        C1B0S c1b0s = C1B0S.LIZ;
                        String str4 = str2;
                        c1b0s.getClass();
                        C1B0S.LJFF(str4, false);
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(IMGameRoomStatusRspV2 iMGameRoomStatusRspV2) {
                        int iLIZ;
                        Message messageLJII;
                        IMGameRoomStatusRspV2 rsp = iMGameRoomStatusRspV2;
                        Intrinsics.checkNotNullParameter(rsp, "rsp");
                        if (rsp.LJJLIIIJLJLI() != null) {
                            String str4 = str;
                            String str5 = str2;
                            C1B0S c1b0s = C1B0S.LIZ;
                            C1B0R c1b0rLJJLIIIJLJLI = rsp.LJJLIIIJLJLI();
                            if (c1b0rLJJLIIIJLJLI != null) {
                                iLIZ = c1b0rLJJLIIIJLJLI.LIZ();
                            } else {
                                iLIZ = 1;
                            }
                            c1b0s.getClass();
                            if (str5 != null && str5.length() != 0 && (messageLJII = C1745320vPT.LIZ().LJII(str4, str5)) != null && 82 == messageLJII.getMsgType()) {
                                BaseContent baseContentLIZ = C576640Mcl.LIZ(messageLJII);
                                if (baseContentLIZ instanceof IMGameInviteV2Content) {
                                    ((IMGameInviteV2Content) baseContentLIZ).setStatus(iLIZ);
                                }
                                messageLJII.setContent(GsonUtil.LJIIJJI(baseContentLIZ));
                                MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                                UpdateMessageParam.LJIIIIZZ.getClass();
                                messageOperatorImplLIZ.LJIILIIL(messageLJII, null, UpdateMessageParam.LJIIJ);
                            }
                        }
                    }
                });
            }
        }
    }

    public static IMGameRoomReqBody LIZJ(String str, String str2, String str3) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
            ConcurrentHashMap<String, C961630b1S> concurrentHashMap = LIZIZ;
            if (!concurrentHashMap.containsKey(str)) {
                concurrentHashMap.put(str, new C961630b1S(true, 0L));
                IMGameRoomReqBody iMGameRoomReqBody = new IMGameRoomReqBody();
                iMGameRoomReqBody.addRoomInfo(new IMGameRoomInfo(str, str3, str2));
                return iMGameRoomReqBody;
            }
            C961630b1S c961630b1S = concurrentHashMap.get(str);
            if (c961630b1S != null && !c961630b1S.LIZ && System.currentTimeMillis() - c961630b1S.LIZIZ > 180000) {
                c961630b1S.LIZ = true;
                c961630b1S.LIZIZ = 0L;
                IMGameRoomReqBody iMGameRoomReqBody2 = new IMGameRoomReqBody();
                iMGameRoomReqBody2.addRoomInfo(new IMGameRoomInfo(str, str3, str2));
                return iMGameRoomReqBody2;
            }
            return null;
        }
        return null;
    }

    public static void LJ(String str, String str2, List list) {
        IMGameRoomInfo iMGameRoomInfo;
        Message messageLJII;
        if (str2 != null && str2.length() != 0 && !list.isEmpty() && (iMGameRoomInfo = (IMGameRoomInfo) list.get(0)) != null && (messageLJII = C1745320vPT.LIZ().LJII(str, str2)) != null) {
            if (79 == messageLJII.getMsgType()) {
                BaseContent baseContentLIZ = C576640Mcl.LIZ(messageLJII);
                if (baseContentLIZ instanceof IMGameInviteContent) {
                    ((IMGameInviteContent) baseContentLIZ).setStatus(iMGameRoomInfo.getStatus());
                }
                messageLJII.setContent(GsonUtil.LJIIJJI(baseContentLIZ));
                MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                UpdateMessageParam.LJIIIIZZ.getClass();
                messageOperatorImplLIZ.LJIILIIL(messageLJII, null, UpdateMessageParam.LJIIJ);
                return;
            }
            if (96 != messageLJII.getMsgType()) {
                return;
            }
            BaseContent baseContentLIZ2 = C576640Mcl.LIZ(messageLJII);
            if (baseContentLIZ2 instanceof IMCloudGameInviteContent) {
                ((IMCloudGameInviteContent) baseContentLIZ2).setStatus(iMGameRoomInfo.getStatus());
            }
            messageLJII.setContent(GsonUtil.LJIIJJI(baseContentLIZ2));
            MessageOperatorImpl messageOperatorImplLIZ2 = C1745320vPT.LIZ();
            UpdateMessageParam.LJIIIIZZ.getClass();
            messageOperatorImplLIZ2.LJIILIIL(messageLJII, null, UpdateMessageParam.LJIIJ);
        }
    }

    public static void LIZ(final String str, final String str2, String str3, String str4) {
        IMGameRoomReqBody iMGameRoomReqBodyLIZJ = LIZJ(str2, str3, str4);
        if (iMGameRoomReqBodyLIZJ != null) {
            IMGameApi iMGameApi = C166V.LIZ;
            Observable<IMGameRoomStatusRsp> roomStatus = C166V.LIZ.getRoomStatus(iMGameRoomReqBodyLIZJ);
            Intrinsics.checkNotNullExpressionValue(roomStatus, "getRoomStatus(...)");
            roomStatus.subscribeOn(ImThreadManager.LIZLLL()).subscribe(new Observer<IMGameRoomStatusRsp>() { // from class: X.1B0V
                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    C1B0S c1b0s = C1B0S.LIZ;
                    String str5 = str2;
                    c1b0s.getClass();
                    C1B0S.LJFF(str5, true);
                }

                @Override // io.reactivex.Observer
                public final void onNext(IMGameRoomStatusRsp iMGameRoomStatusRsp) {
                    List<IMGameRoomInfo> listLIZ;
                    IMGameRoomStatusRsp rsp = iMGameRoomStatusRsp;
                    Intrinsics.checkNotNullParameter(rsp, "rsp");
                    C1829360xb1 c1829360xb1LJJLIIIJLJLI = rsp.LJJLIIIJLJLI();
                    if (c1829360xb1LJJLIIIJLJLI != null && (listLIZ = c1829360xb1LJJLIIIJLJLI.LIZ()) != null) {
                        String str5 = str;
                        String str6 = str2;
                        C1B0S.LIZ.getClass();
                        C1B0S.LJ(str5, str6, listLIZ);
                    }
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getCloudGameRoomStatus e=");
                    sb.append(e.getMessage());
                    IMLog.e("IMGameManager", StringBuilderCache.release(sb));
                    C1B0S c1b0s = C1B0S.LIZ;
                    String str5 = str2;
                    c1b0s.getClass();
                    C1B0S.LJFF(str5, false);
                }
            });
        }
    }

    public static void LIZIZ(final String str, final String str2, String str3, String str4) {
        IMGameRoomReqBody iMGameRoomReqBodyLIZJ = LIZJ(str2, str3, str4);
        if (iMGameRoomReqBodyLIZJ != null) {
            IMGameApi iMGameApi = C166V.LIZ;
            Observable<IMGameRoomStatusRsp> roomStatus = C166V.LIZ.getRoomStatus(iMGameRoomReqBodyLIZJ);
            Intrinsics.checkNotNullExpressionValue(roomStatus, "getRoomStatus(...)");
            Observable<IMGameRoomStatusRsp> observableSubscribeOn = roomStatus.subscribeOn(ImThreadManager.LIZLLL());
            if (observableSubscribeOn != null) {
                observableSubscribeOn.subscribe(new Observer<IMGameRoomStatusRsp>() { // from class: X.1B0U
                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                        C1B0S c1b0s = C1B0S.LIZ;
                        String str5 = str2;
                        c1b0s.getClass();
                        C1B0S.LJFF(str5, true);
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(IMGameRoomStatusRsp iMGameRoomStatusRsp) {
                        List<IMGameRoomInfo> listLIZ;
                        IMGameRoomStatusRsp rsp = iMGameRoomStatusRsp;
                        Intrinsics.checkNotNullParameter(rsp, "rsp");
                        C1829360xb1 c1829360xb1LJJLIIIJLJLI = rsp.LJJLIIIJLJLI();
                        if (c1829360xb1LJJLIIIJLJLI != null && (listLIZ = c1829360xb1LJJLIIIJLJLI.LIZ()) != null) {
                            String str5 = str;
                            String str6 = str2;
                            C1B0S.LIZ.getClass();
                            C1B0S.LJ(str5, str6, listLIZ);
                        }
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getRoomStatus e=");
                        sb.append(e.getMessage());
                        IMLog.e("IMGameManager", StringBuilderCache.release(sb));
                        C1B0S c1b0s = C1B0S.LIZ;
                        String str5 = str2;
                        c1b0s.getClass();
                        C1B0S.LJFF(str5, false);
                    }
                });
            }
        }
    }
}
