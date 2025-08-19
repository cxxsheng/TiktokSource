package X;

import android.os.Bundle;
import android.os.Message;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dYW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059010dYW {
    public static final HandlerC1059040dYZ LIZ;
    public static C1059030dYY LIZIZ;
    public static C1059030dYY LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static long LJFF;

    static {
        TransmitHandler transmitHandler = new TransmitHandler() { // from class: X.0dYZ
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Long lValueOf;
                Integer numValueOf;
                Integer numValueOf2;
                long j;
                Long lValueOf2;
                Integer numValueOf3;
                Integer numValueOf4;
                C1059030dYY c1059030dYY;
                String string;
                String string2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i = msg.what;
                Integer numValueOf5 = null;
                Integer numValueOf6 = null;
                String string3 = null;
                Integer numValueOf7 = null;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            long j2 = 0;
                            if (i != 3) {
                                if (i != 4) {
                                    if (i == 5) {
                                        C1059030dYY c1059030dYY2 = C1059010dYW.LIZIZ;
                                        if (c1059030dYY2 != null) {
                                            Bundle data = msg.getData();
                                            if (data != null) {
                                                string2 = data.getString("chunk_result");
                                            } else {
                                                string2 = null;
                                            }
                                            c1059030dYY2.LJJIFFI = string2;
                                        }
                                        C1059030dYY c1059030dYY3 = C1059010dYW.LIZIZ;
                                        if (c1059030dYY3 != null) {
                                            Bundle data2 = msg.getData();
                                            if (data2 != null) {
                                                string = data2.getString("chunk_error_msg");
                                            } else {
                                                string = null;
                                            }
                                            c1059030dYY3.LJJIII = string;
                                        }
                                        C1059030dYY c1059030dYY4 = C1059010dYW.LIZIZ;
                                        if (c1059030dYY4 != null) {
                                            Bundle data3 = msg.getData();
                                            if (data3 != null) {
                                                numValueOf6 = Integer.valueOf(data3.getInt("chunk_error_code"));
                                            }
                                            c1059030dYY4.LJJII = numValueOf6;
                                        }
                                        C1059010dYW.LIZLLL = true;
                                        if (C1059010dYW.LJ) {
                                            C1059010dYW.LJIIL(false);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                C1059030dYY c1059030dYY5 = C1059010dYW.LIZIZ;
                                if (c1059030dYY5 == null) {
                                    return;
                                }
                                Bundle data4 = msg.getData();
                                if (data4 != null) {
                                    j2 = data4.getLong("key_finish_ts");
                                }
                                c1059030dYY5.LJIJJ = j2;
                                return;
                            }
                            C1059030dYY c1059030dYY6 = C1059010dYW.LIZIZ;
                            if (c1059030dYY6 != null) {
                                Bundle data5 = msg.getData();
                                if (data5 != null) {
                                    j2 = data5.getLong("key_finish_ts");
                                }
                                c1059030dYY6.LJIJ = j2;
                            }
                            C1059030dYY c1059030dYY7 = C1059010dYW.LIZIZ;
                            if (c1059030dYY7 != null) {
                                Bundle data6 = msg.getData();
                                if (data6 != null) {
                                    string3 = data6.getString("key_image_type");
                                }
                                c1059030dYY7.LJIJI = string3;
                            }
                            C1059010dYW.LJ = true;
                            if (!C1059010dYW.LIZLLL && ((c1059030dYY = C1059010dYW.LIZIZ) == null || c1059030dYY.LJIJJLI)) {
                                return;
                            }
                            C1059010dYW.LJIIL(false);
                            return;
                        }
                        Bundle data7 = msg.getData();
                        if (data7 != null) {
                            lValueOf2 = Long.valueOf(data7.getLong("key_finish_ts"));
                        } else {
                            lValueOf2 = null;
                        }
                        Bundle data8 = msg.getData();
                        if (data8 != null) {
                            numValueOf3 = Integer.valueOf(data8.getInt("key_first_cache_miss"));
                        } else {
                            numValueOf3 = null;
                        }
                        Bundle data9 = msg.getData();
                        if (data9 != null) {
                            numValueOf4 = Integer.valueOf(data9.getInt("key_reply_cache_miss"));
                        } else {
                            numValueOf4 = null;
                        }
                        Bundle data10 = msg.getData();
                        if (data10 != null) {
                            numValueOf7 = Integer.valueOf(data10.getInt("key_button_cache_miss"));
                        }
                        C1059010dYW.LIZJ(lValueOf2, numValueOf3, numValueOf4, numValueOf7, true, true);
                        return;
                    }
                    C1059030dYY c1059030dYY8 = C1059010dYW.LIZIZ;
                    if (c1059030dYY8 != null) {
                        c1059030dYY8.LJFF = true;
                    }
                    Bundle data11 = msg.getData();
                    if (data11 != null) {
                        j = data11.getLong("key_finish_ts");
                    } else {
                        j = -1;
                    }
                    C1059010dYW.LIZJ(Long.valueOf(j), null, null, null, false, true);
                    return;
                }
                Bundle data12 = msg.getData();
                if (data12 != null) {
                    lValueOf = Long.valueOf(data12.getLong("key_finish_ts"));
                } else {
                    lValueOf = null;
                }
                Bundle data13 = msg.getData();
                if (data13 != null) {
                    numValueOf = Integer.valueOf(data13.getInt("key_first_cache_miss"));
                } else {
                    numValueOf = null;
                }
                Bundle data14 = msg.getData();
                if (data14 != null) {
                    numValueOf2 = Integer.valueOf(data14.getInt("key_reply_cache_miss"));
                } else {
                    numValueOf2 = null;
                }
                Bundle data15 = msg.getData();
                if (data15 != null) {
                    numValueOf5 = Integer.valueOf(data15.getInt("key_button_cache_miss"));
                }
                C1059010dYW.LIZJ(lValueOf, numValueOf, numValueOf2, numValueOf5, false, false);
            }
        };
        QmiHandler.setName2(transmitHandler, "CommentPageLoadTimer_<clinit>_mHandler");
        LIZ = (HandlerC1059040dYZ) transmitHandler;
    }

    public static void LJI() {
        C1059030dYY c1059030dYYLJ = LJ(false);
        if (c1059030dYYLJ != null && c1059030dYYLJ.LIZIZ() >= 0 && c1059030dYYLJ.LIZ() >= 0 && c1059030dYYLJ.LIZLLL() >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentPageLoadTimer: logRecorderInfo(): duration = ");
            sb.append(LJFF(false));
            sb.append(" phrase1 = ");
            sb.append(c1059030dYYLJ.LIZ());
            sb.append(" phrase2 = ");
            sb.append(c1059030dYYLJ.LIZIZ());
            sb.append(" phrase3 = ");
            sb.append(c1059030dYYLJ.LIZLLL());
            sb.append(" is_first = ");
            sb.append(c1059030dYYLJ.LIZ);
            sb.append(" list_count = ");
            sb.append(c1059030dYYLJ.LJI);
            sb.append(" first_cache_miss = ");
            sb.append(c1059030dYYLJ.LJJIIJZLJL);
            sb.append(" reply_cache_miss = ");
            sb.append(c1059030dYYLJ.LJJIIZ);
            sb.append(" button_cache_miss = ");
            sb.append(c1059030dYYLJ.LJJIIZI);
            sb.append(" event_type = ");
            String str = c1059030dYYLJ.LIZLLL;
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append(" method_name = ");
            sb.append("optimize");
            C1053000dOp.LJI(StringBuilderCache.release(sb));
        }
    }

    public static C1059030dYY LJ(boolean z) {
        if (z) {
            return LIZJ;
        }
        return LIZIZ;
    }

    public static long LJFF(boolean z) {
        C1059030dYY c1059030dYYLJ = LJ(z);
        if (c1059030dYYLJ != null) {
            return c1059030dYYLJ.LIZJ();
        }
        return -1L;
    }

    @JvmStatic
    public static final void LIZ(boolean z) {
        C1059030dYY c1059030dYYLJ = LJ(z);
        if (c1059030dYYLJ == null) {
            return;
        }
        c1059030dYYLJ.LJIIIZ = System.currentTimeMillis();
        c1059030dYYLJ.LJIILJJIL = "data_load";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPageLoadTimer: beginNetworkLoad(), isReplyList=");
        sb.append(z);
        C1053000dOp.LJII(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJIIL(boolean z) {
        C1059030dYY c1059030dYYLJ = LJ(z);
        if (c1059030dYYLJ == null) {
            return;
        }
        InterfaceC1059050dYa interfaceC1059050dYa = c1059030dYYLJ.LJIILL;
        if (interfaceC1059050dYa != null) {
            interfaceC1059050dYa.LIZ(true, c1059030dYYLJ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPageLoadTimer: finishRecord(): duration = ");
        sb.append(LJFF(z));
        C1053000dOp.LJII(StringBuilderCache.release(sb));
        LJI();
        if (z) {
            LIZJ = null;
            return;
        }
        LIZIZ = null;
        LIZLLL = false;
        LJ = false;
    }

    public static void LJIIJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C1059030dYY c1059030dYYLJ = LJ(false);
        if (c1059030dYYLJ == null || c1059030dYYLJ.LJIIJ <= 0) {
            return;
        }
        c1059030dYYLJ.LJIILJJIL = "none_block";
        HandlerC1059040dYZ handlerC1059040dYZ = LIZ;
        QmiHandler.removeMessages2(handlerC1059040dYZ, 3);
        Message message = new Message();
        message.what = 3;
        Bundle bundle = new Bundle();
        bundle.putLong("key_finish_ts", System.currentTimeMillis());
        bundle.putString("key_image_type", type);
        message.setData(bundle);
        handlerC1059040dYZ.sendMessageDelayed(message, 300L);
    }

    public static void LJII(String result, Throwable th) {
        String message;
        Intrinsics.checkNotNullParameter(result, "result");
        C1059030dYY c1059030dYYLJ = LJ(false);
        if (c1059030dYYLJ == null) {
            return;
        }
        c1059030dYYLJ.LJIILJJIL = "none_block";
        c1059030dYYLJ.LJJI = System.currentTimeMillis();
        HandlerC1059040dYZ handlerC1059040dYZ = LIZ;
        QmiHandler.removeMessages2(handlerC1059040dYZ, 5);
        Message message2 = new Message();
        message2.what = 5;
        Bundle bundle = new Bundle();
        bundle.putString("chunk_result", result);
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            bundle.putInt("chunk_error_code", apiServerException.getErrorCode());
            bundle.putString("chunk_error_msg", apiServerException.getErrorMsg());
        } else {
            bundle.putInt("chunk_error_code", C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), th));
            if (th == null || (message = th.getMessage()) == null) {
                message = "unknown error";
            }
            bundle.putString("chunk_error_msg", message);
        }
        message2.setData(bundle);
        handlerC1059040dYZ.sendMessageDelayed(message2, 300L);
    }

    @JvmStatic
    public static final void LJIIIIZZ(boolean z, Exception exc) {
        String message;
        C1059030dYY c1059030dYYLJ = LJ(z);
        if (c1059030dYYLJ == null) {
            return;
        }
        c1059030dYYLJ.LJIIJ = System.currentTimeMillis();
        c1059030dYYLJ.LJIILJJIL = "none_block";
        if (exc instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) exc;
            c1059030dYYLJ.LJIIL = apiServerException.getErrorCode();
            c1059030dYYLJ.LJIILIIL = apiServerException.getErrorMsg();
        } else {
            c1059030dYYLJ.LJIIL = C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc);
            if (exc == null || (message = exc.getMessage()) == null) {
                message = "unknown error";
            }
            c1059030dYYLJ.LJIILIIL = message;
        }
        C1053000dOp.LJII("CommentPageLoadTimer: onDataLoadFailed, error_code = " + Integer.valueOf(c1059030dYYLJ.LJIIL) + ", , isReplyList=" + z);
        InterfaceC1059050dYa interfaceC1059050dYa = c1059030dYYLJ.LJIILL;
        if (interfaceC1059050dYa != null) {
            interfaceC1059050dYa.LIZ(false, c1059030dYYLJ);
        }
        LJI();
        if (z) {
            LIZJ = null;
            return;
        }
        LIZIZ = null;
        LIZLLL = false;
        LJ = false;
    }

    @JvmStatic
    public static final void LJIIIZ(int i, long j, boolean z) {
        long jCurrentTimeMillis;
        C1059030dYY c1059030dYYLJ = LJ(z);
        if (c1059030dYYLJ == null) {
            return;
        }
        if (c1059030dYYLJ.LJIILLIIL) {
            jCurrentTimeMillis = System.currentTimeMillis() + 1;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        c1059030dYYLJ.LJIIJ = jCurrentTimeMillis;
        c1059030dYYLJ.LJI = i;
        c1059030dYYLJ.LJII = j;
        c1059030dYYLJ.LJIILJJIL = "data_ui";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPageLoadTimer: onDataLoadSuccess(), commentCount = ");
        sb.append(i);
        sb.append(", , isReplyList=");
        sb.append(z);
        C1053000dOp.LJII(StringBuilderCache.release(sb));
        if (i == 0) {
            if (!z) {
                LJFF = LJFF(false);
            }
            c1059030dYYLJ.LJIILJJIL = "none_block";
            InterfaceC1059050dYa interfaceC1059050dYa = c1059030dYYLJ.LJIILL;
            if (interfaceC1059050dYa != null) {
                interfaceC1059050dYa.LIZ(true, c1059030dYYLJ);
            }
            LJI();
            if (z) {
                LIZJ = null;
                return;
            }
            LIZIZ = null;
            LIZLLL = false;
            LJ = false;
        }
    }

    public static void LJIIJJI(boolean z, VideoCommentPageParam videoCommentPageParam, boolean z2, int i) {
        int i2 = 0;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            videoCommentPageParam = null;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        C1059030dYY c1059030dYYLJ = LJ(z2);
        if (c1059030dYYLJ != null && c1059030dYYLJ.LJIIJ > 0) {
            c1059030dYYLJ.LJIILJJIL = "none_block";
            if (!z) {
                if (z2) {
                    i2 = 2;
                }
                HandlerC1059040dYZ handlerC1059040dYZ = LIZ;
                QmiHandler.removeMessages2(handlerC1059040dYZ, i2);
                Message message = new Message();
                message.what = i2;
                Bundle bundle = new Bundle();
                bundle.putLong("key_finish_ts", System.currentTimeMillis());
                if (videoCommentPageParam != null) {
                    bundle.putInt("key_first_cache_miss", videoCommentPageParam.getFirstCacheMissCount());
                    bundle.putInt("key_reply_cache_miss", videoCommentPageParam.getReplyCacheMissCount());
                    bundle.putInt("key_button_cache_miss", videoCommentPageParam.getButtonCacheMissCount());
                }
                message.setData(bundle);
                handlerC1059040dYZ.sendMessageDelayed(message, 300L);
                return;
            }
            LIZJ(Long.valueOf(System.currentTimeMillis()), null, null, null, false, true);
        }
    }

    @JvmStatic
    public static final void LIZJ(Long l, Integer num, Integer num2, Integer num3, boolean z, boolean z2) {
        C1059030dYY c1059030dYYLJ = LJ(z);
        if (c1059030dYYLJ != null && l != null) {
            l.longValue();
            c1059030dYYLJ.LJIIJJI = l.longValue();
            c1059030dYYLJ.LJJIIJZLJL = num;
            c1059030dYYLJ.LJJIIZ = num2;
            c1059030dYYLJ.LJJIIZI = num3;
            if (!z) {
                LJFF = LJFF(false);
            }
            if (z2) {
                LJIIL(z);
            }
        }
    }

    public static C1059030dYY LIZIZ(boolean z, String requestType, boolean z2, String eventType, InterfaceC1059050dYa interfaceC1059050dYa, boolean z3, boolean z4, int i) {
        boolean z5 = z4;
        boolean z6 = z3;
        InterfaceC1059050dYa interfaceC1059050dYa2 = interfaceC1059050dYa;
        if ((i & 16) != 0) {
            interfaceC1059050dYa2 = null;
        }
        if ((i & 32) != 0) {
            z6 = false;
        }
        if ((i & 64) != 0) {
            z5 = false;
        }
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPageLoadTimer: beginRecord(): isFirst = ");
        sb.append(z);
        sb.append(", eventType=");
        sb.append(eventType);
        sb.append(", isPreload=");
        sb.append(z6);
        sb.append(", isReplyList=");
        sb.append(z5);
        C1053000dOp.LJII(StringBuilderCache.release(sb));
        if (z6) {
            return LJ(z5);
        }
        if (z5) {
            QmiHandler.removeMessages2(LIZ, 2);
            C1059030dYY c1059030dYY = new C1059030dYY(z, requestType, z2, eventType, System.currentTimeMillis(), interfaceC1059050dYa2);
            LIZJ = c1059030dYY;
            return c1059030dYY;
        }
        HandlerC1059040dYZ handlerC1059040dYZ = LIZ;
        QmiHandler.removeMessages2(handlerC1059040dYZ, 0);
        QmiHandler.removeMessages2(handlerC1059040dYZ, 1);
        QmiHandler.removeMessages2(handlerC1059040dYZ, 4);
        QmiHandler.removeMessages2(handlerC1059040dYZ, 3);
        LIZIZ = new C1059030dYY(z, requestType, z2, eventType, System.currentTimeMillis(), interfaceC1059050dYa2);
        handlerC1059040dYZ.sendEmptyMessageDelayed(1, 5000L);
        return LIZIZ;
    }
}
