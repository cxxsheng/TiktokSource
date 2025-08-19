package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg;
import com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.VersionChangeParams;
import com.ss.android.ugc.aweme.feedliveshare.sync.notifier.OperatorSyncNotifier;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.147C, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C147C implements AnonymousClass1475 {
    public static final ConcurrentHashMap<String, WeakReference<C147C>> h = new ConcurrentHashMap<>();
    public boolean a;
    public TransmitHandler b;
    public InterfaceC1668290tPE c;
    public AnonymousClass1484 d;
    public C147M e;
    public final C202551147e f = new C148T() { // from class: X.147e
        @Override // X.C148T
        public final void LIZ() {
            String simpleName = C202551147e.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            C147P.LIZ(simpleName, "init");
            C147I c147i = new C147I() { // from class: X.147U
                @Override // X.C147I
                public final Integer LIZ() {
                    return null;
                }

                @Override // X.C147I
                public final Boolean LJ(C202549147c c202549147c) {
                    return Boolean.TRUE;
                }

                @Override // X.C147I
                public final void LIZLLL(C202549147c c202549147c) {
                    C147I c147i2 = this.LIZ;
                    if (c147i2 != null) {
                        c147i2.LIZIZ(this.LIZIZ);
                    }
                }

                @Override // X.C147I
                public final void LIZJ(C202549147c c202549147c) {
                    Object objFromJson;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("wrapper:");
                    sb.append(c202549147c);
                    IMLog.i(StringBuilderCache.release(sb));
                    if (c202549147c != null && !TextUtils.isEmpty(c202549147c.a) && c202549147c.c == null) {
                        C148U c148u = AnonymousClass1477.i;
                        String str = c202549147c.a;
                        if (c148u.a == null) {
                            c148u.a = new GsonBuilder().create();
                        }
                        Gson gson = c148u.a;
                        if (gson != null) {
                            objFromJson = GsonProtectorUtils.fromJson(gson, str, (Class<Object>) Msg.class);
                        } else {
                            objFromJson = null;
                        }
                        c202549147c.c = (Msg) objFromJson;
                    }
                    C147I c147i2 = this.LIZ;
                    if (c147i2 != null) {
                        c147i2.LIZIZ(this.LIZIZ);
                    }
                }
            };
            this.LIZ = c147i;
            C147I c147i2 = new C147I() { // from class: X.147J
                public final C148X[] LIZLLL = {new C148X() { // from class: X.147Z
                    @Override // X.C148X
                    public final boolean LIZIZ(C202549147c c202549147c) {
                        return true;
                    }

                    @Override // X.C148X
                    public final boolean LIZ(C202549147c c202549147c) {
                        Integer cmd;
                        String fid;
                        Msg msg;
                        Msg msg2;
                        Msg msg3;
                        if (c202549147c != null && (msg3 = c202549147c.c) != null) {
                            cmd = msg3.getCmd();
                        } else {
                            cmd = null;
                        }
                        if (cmd == null) {
                            if (C148D.LIZ()) {
                                IMLog.e("MsgLogger", "---originCmd is null, return false");
                            }
                            return false;
                        }
                        if (cmd.intValue() >= 1000) {
                            AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                            if (AnonymousClass1477.d == 10) {
                                if (c202549147c != null && (msg2 = c202549147c.c) != null) {
                                    fid = msg2.getFid();
                                } else {
                                    fid = null;
                                }
                                if (TextUtils.equals(fid, null)) {
                                    if (C148D.LIZ()) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("---信令由房主发送 msgSourceSecUid:");
                                        sb.append(fid);
                                        sb.append(", roomOwnerSecUid:");
                                        sb.append((String) null);
                                        IMLog.e("MsgLogger", StringBuilderCache.release(sb));
                                    }
                                    return false;
                                }
                                if (c202549147c != null && (msg = c202549147c.c) != null) {
                                    msg.setCmd(Integer.valueOf(cmd.intValue() - 1000));
                                }
                            } else {
                                if (C148D.LIZ()) {
                                    IMLog.e("MsgLogger", "---inFsPreviewMode is false, return false");
                                }
                                return false;
                            }
                        }
                        return true;
                    }
                }, new C148X() { // from class: X.147i
                    @Override // X.C148X
                    public final boolean LIZ(C202549147c c202549147c) {
                        Msg msg;
                        if (c202549147c != null && (msg = c202549147c.c) != null && msg.getCmd() != null) {
                            return true;
                        }
                        if (C148D.LIZ()) {
                            IMLog.e("MsgLogger", "---wrapper?.msgReceived?.cmd is null, return false");
                        }
                        C147P.LIZ("DataPreCheck", "receiveMsgPreCheck() cmd is null");
                        return false;
                    }

                    @Override // X.C148X
                    public final boolean LIZIZ(C202549147c c202549147c) {
                        Msg msg;
                        if (c202549147c != null && (msg = c202549147c.b) != null && msg.getCmd() != null) {
                            return true;
                        }
                        if (C148D.LIZ()) {
                            IMLog.e("MsgLogger", "---wrapper?.msgToSend?.cmd is null, return false");
                        }
                        C147P.LIZ("DataPreCheck", "sendMsgPreCheck() cmd is null");
                        return false;
                    }
                }, new C148X() { // from class: X.147G
                    public Integer LIZ;

                    @Override // X.C148X
                    public final boolean LIZ(C202549147c c202549147c) {
                        Msg msg;
                        Integer v;
                        int iIntValue;
                        String fid;
                        int iIntValue2;
                        if (c202549147c != null && (msg = c202549147c.c) != null && (v = msg.getV()) != null) {
                            int iIntValue3 = v.intValue();
                            Integer num = this.LIZ;
                            int iIntValue4 = -1;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = -1;
                            }
                            boolean z = false;
                            if (iIntValue3 < iIntValue) {
                                return false;
                            }
                            InterfaceC202573148a interfaceC202573148a = c202549147c.e;
                            if (interfaceC202573148a != null && interfaceC202573148a.isHost()) {
                                z = true;
                            }
                            if (z) {
                                Integer num2 = this.LIZ;
                                if (num2 != null) {
                                    iIntValue2 = num2.intValue();
                                } else {
                                    iIntValue2 = -1;
                                }
                                if (iIntValue3 > iIntValue2) {
                                    LIZJ(-4, null);
                                }
                            }
                            Integer num3 = this.LIZ;
                            if (num3 != null) {
                                iIntValue4 = num3.intValue();
                            }
                            if (iIntValue3 > iIntValue4) {
                                Msg msg2 = c202549147c.c;
                                if (msg2 != null) {
                                    fid = msg2.getFid();
                                } else {
                                    fid = null;
                                }
                                VersionChangeParams versionChangeParams = new VersionChangeParams(z, iIntValue3, fid);
                                C147P.LIZLLL("times -- reset");
                                C147Q.LIZLLL = 0L;
                                C147Q.LJ = 0L;
                                C147Q.LJFF = 0L;
                                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                                AnonymousClass1477.j = iIntValue3;
                                LIZJ(-7, versionChangeParams);
                                AnonymousClass1471.LIZ(anonymousClass1477, null);
                                C147D c147d = AnonymousClass1477.h;
                                if (c147d != null) {
                                    c147d.LIZ(null);
                                    c147d.a.clear();
                                    c147d.c = null;
                                }
                            }
                            this.LIZ = Integer.valueOf(iIntValue3);
                        }
                        return true;
                    }

                    @Override // X.C148X
                    public final boolean LIZIZ(C202549147c c202549147c) {
                        Msg msg;
                        boolean z;
                        boolean z2;
                        Msg msg2;
                        Integer cmd;
                        Integer cmd2;
                        Integer cmd3;
                        Object data;
                        Integer num;
                        int iIntValue;
                        Integer cmd4;
                        InterfaceC202573148a interfaceC202573148a;
                        if (c202549147c != null) {
                            msg = c202549147c.b;
                        } else {
                            msg = null;
                        }
                        if (msg == null) {
                            IMLog.LIZJ("wrapper?.msgToSend is null ,return false");
                            return false;
                        }
                        if (c202549147c != null && (interfaceC202573148a = c202549147c.e) != null && interfaceC202573148a.isHost()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Msg msg3 = c202549147c.b;
                        if (msg3 != null && (cmd4 = msg3.getCmd()) != null && cmd4.intValue() == -5) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            Msg msg4 = c202549147c.b;
                            if (msg4 != null) {
                                data = msg4.getData();
                            } else {
                                data = null;
                            }
                            if (data instanceof Integer) {
                                num = (Integer) data;
                            } else {
                                num = null;
                            }
                            int iIntValue2 = -1;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = -1;
                            }
                            Integer num2 = this.LIZ;
                            if (num2 != null) {
                                iIntValue2 = num2.intValue();
                            }
                            if (iIntValue > iIntValue2) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("更新index,targetIndex:");
                                sb.append(iIntValue);
                                sb.append(",curHostIndex:");
                                sb.append(this.LIZ);
                                IMLog.LIZJ(StringBuilderCache.release(sb));
                                this.LIZ = Integer.valueOf(iIntValue);
                                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                                AnonymousClass1477.j = iIntValue;
                                C147Q.LIZLLL(C147Q.LIZIZ());
                                LIZJ(-5, null);
                                if (!z) {
                                    LIZJ(-3, null);
                                    AnonymousClass1471.LIZ(anonymousClass1477, null);
                                }
                            }
                            if (C148D.LIZ()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("内部消息截断,targetIndex:");
                                sb2.append(iIntValue);
                                sb2.append(",  return false");
                                IMLog.e("MsgLogger", StringBuilderCache.release(sb2));
                            }
                            return false;
                        }
                        Msg msg5 = c202549147c.b;
                        if ((msg5 != null && (cmd3 = msg5.getCmd()) != null && cmd3.intValue() == -8) || ((msg2 = c202549147c.b) != null && (cmd = msg2.getCmd()) != null && cmd.intValue() == -9)) {
                            Msg msg6 = c202549147c.b;
                            if (msg6 != null && (cmd2 = msg6.getCmd()) != null) {
                                LIZJ(cmd2.intValue(), null);
                                if (C148D.LIZ()) {
                                    IMLog.e("MsgLogger", "通知外部投屏者有变化, return false");
                                }
                            }
                            AnonymousClass1471.LIZ(AnonymousClass1477.a, null);
                            return false;
                        }
                        Integer num3 = this.LIZ;
                        if (num3 == null) {
                            if (C148D.LIZ()) {
                                IMLog.e("MsgLogger", "this.curHostIndex is null, return false");
                            }
                            return false;
                        }
                        Msg msg7 = c202549147c.b;
                        if (msg7 != null) {
                            msg7.setV(num3);
                        }
                        return true;
                    }

                    public static void LIZJ(int i, Object obj) {
                        Msg msg;
                        C147S c147s = AnonymousClass1477.e;
                        if (c147s != null) {
                            msg = (Msg) c147s.LIZ(Msg.class);
                        } else {
                            msg = null;
                        }
                        if (C148D.LIZ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("通知外部投屏者有变化,获取新Msg对象,msg：");
                            sb.append(msg);
                            IMLog.e("MsgLogger", StringBuilderCache.release(sb));
                        }
                        if (msg != null) {
                            msg.setCmd(Integer.valueOf(i));
                            msg.setData(obj);
                        }
                        C147C c147c = AnonymousClass1477.f;
                        if (c147c != null) {
                            c147c.LIZ(msg);
                        }
                    }
                }, new C148X() { // from class: X.147h
                    public String LIZ = "";

                    @Override // X.C148X
                    public final boolean LIZIZ(C202549147c c202549147c) {
                        return true;
                    }

                    @Override // X.C148X
                    public final boolean LIZ(C202549147c c202549147c) {
                        String to;
                        Msg msg;
                        if (c202549147c != null && (msg = c202549147c.c) != null) {
                            to = msg.getTo();
                        } else {
                            to = null;
                        }
                        if (TextUtils.isEmpty(to)) {
                            return true;
                        }
                        if (TextUtils.isEmpty(this.LIZ)) {
                            String secUid = C10W6.LIZJ().getSecUid();
                            if (secUid == null) {
                                secUid = "";
                            }
                            this.LIZ = secUid;
                        }
                        if (TextUtils.equals(this.LIZ, to)) {
                            return true;
                        }
                        return false;
                    }
                }, new C148X() { // from class: X.147R
                    public final String LIZ = C10W6.LIZJ().getSecUid();
                    public final String LIZIZ = C10W6.LIZJ().getUid();
                    public String LIZJ;

                    @Override // X.C148X
                    public final boolean LIZIZ(C202549147c c202549147c) {
                        Msg msg;
                        if (c202549147c != null && (msg = c202549147c.b) != null) {
                            msg.setFid(this.LIZ);
                            msg.setFrom(this.LIZIZ);
                            return true;
                        }
                        return true;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
                    /* JADX WARN: Removed duplicated region for block: B:29:0x0057 A[PHI: r5
                      0x0057: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:27:0x0054, B:8:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // X.C148X
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean LIZ(X.C202549147c r7) {
                        /*
                            r6 = this;
                            r1 = 0
                            if (r7 == 0) goto L53
                            com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg r0 = r7.c
                            if (r0 == 0) goto L53
                            java.lang.String r5 = r0.getFid()
                        Lb:
                            com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg r0 = r7.c
                            if (r0 == 0) goto L57
                            java.lang.Integer r4 = r0.getCmd()
                        L13:
                            java.lang.String r0 = r6.LIZ
                            boolean r0 = android.text.TextUtils.equals(r5, r0)
                            r2 = 1
                            r3 = r0 ^ 1
                            if (r3 == 0) goto L52
                            if (r4 == 0) goto L52
                            int r0 = r4.intValue()
                            if (r0 != r2) goto L52
                            java.lang.String r0 = r6.LIZJ
                            boolean r0 = android.text.TextUtils.equals(r0, r5)
                            if (r0 != 0) goto L52
                            r6.LIZJ = r5
                            X.147S r2 = X.AnonymousClass1477.e
                            if (r2 == 0) goto L4b
                            java.lang.Class<com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg> r0 = com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg.class
                            X.148y r1 = r2.LIZ(r0)
                            com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg r1 = (com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg) r1
                            if (r1 == 0) goto L4b
                            r0 = -6
                            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                            r1.setCmd(r0)
                            java.lang.String r0 = r6.LIZJ
                            r1.setFid(r0)
                        L4b:
                            X.147C r0 = X.AnonymousClass1477.f
                            if (r0 == 0) goto L52
                            r0.LIZ(r1)
                        L52:
                            return r3
                        L53:
                            r5 = r1
                            if (r7 == 0) goto L57
                            goto Lb
                        L57:
                            r4 = r1
                            goto L13
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C147R.LIZ(X.147c):boolean");
                    }
                }, new C148X() { // from class: X.147g
                    @Override // X.C148X
                    public final boolean LIZIZ(C202549147c c202549147c) {
                        return true;
                    }

                    @Override // X.C148X
                    public final boolean LIZ(C202549147c c202549147c) {
                        Msg msg;
                        if (c202549147c != null && (msg = c202549147c.c) != null) {
                            Integer cmd = msg.getCmd();
                            if (cmd != null) {
                                if (cmd.intValue() == 1) {
                                    return new C148A().LIZ(msg);
                                }
                                if (cmd.intValue() == 2) {
                                    return new AnonymousClass1489().LIZ(msg);
                                }
                                if (cmd.intValue() == 3) {
                                    return C147Q.LIZJ(msg, Boolean.TRUE);
                                }
                                if (cmd.intValue() == 4) {
                                    return C147Q.LIZJ(msg, Boolean.TRUE);
                                }
                                if (cmd.intValue() == 5) {
                                    return C147Q.LIZJ(msg, Boolean.TRUE);
                                }
                                if (cmd.intValue() == 6) {
                                    return C147Q.LIZJ(msg, Boolean.TRUE);
                                }
                                if (cmd.intValue() == 7) {
                                    return C147Q.LIZJ(msg, Boolean.TRUE);
                                }
                                if (cmd.intValue() == 8) {
                                    return C147Q.LIZJ(msg, Boolean.TRUE);
                                }
                            }
                            return new C148A().LIZ(msg);
                        }
                        return false;
                    }
                }};

                @Override // X.C147I
                public final Integer LIZ() {
                    return null;
                }

                @Override // X.C147I
                public final Boolean LJ(C202549147c c202549147c) {
                    Msg msg;
                    Integer cmd;
                    boolean z = false;
                    if (c202549147c != null && (msg = c202549147c.b) != null && (cmd = msg.getCmd()) != null && cmd.intValue() == 7) {
                        z = true;
                    }
                    return Boolean.valueOf(!z);
                }

                @Override // X.C147I
                public final void LIZJ(C202549147c c202549147c) {
                    Boolean boolValueOf;
                    String str;
                    if (C148D.LIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("wrapper:");
                        sb.append(c202549147c);
                        IMLog.i("MsgLogger", StringBuilderCache.release(sb));
                    }
                    int length = this.LIZLLL.length;
                    int i = 0;
                    for (int i2 = 0; i2 < length; i2++) {
                        C148X c148x = this.LIZLLL[i2];
                        String simpleName2 = null;
                        if (c148x != null) {
                            boolValueOf = Boolean.valueOf(c148x.LIZ(c202549147c));
                        } else {
                            boolValueOf = null;
                        }
                        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            if (c202549147c != null) {
                                str = c202549147c.a;
                            } else {
                                str = null;
                            }
                            BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
                            if (bizMsgSynchronizer != null && (bizMsgSynchronizer.LIZIZ instanceof OperatorSyncNotifier)) {
                                i = 1;
                            }
                            C148X c148x2 = this.LIZLLL[i2];
                            if (c148x2 != null) {
                                simpleName2 = c148x2.getClass().getSimpleName();
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("raw_data", str);
                            eventMapBuilderNewBuilder.appendParam("is_operator", i);
                            eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, simpleName2);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("xr_feed_share_msg_receive_intercept", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.util.FlsMonitorHelper", "com.ss.android.ugc.aweme.feedliveshare.util.FlsMonitorHelper", "mobFeedShareMsgReceiveIntercept", "(Ljava/lang/String;ILjava/lang/String;)V", "0");
                            return;
                        }
                    }
                    C147I c147i3 = this.LIZ;
                    if (c147i3 != null) {
                        c147i3.LIZIZ(this.LIZIZ);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:30:0x009e  */
                @Override // X.C147I
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZLLL(X.C202549147c r18) {
                    /*
                        r17 = this;
                        boolean r0 = X.C148D.LIZ()
                        r5 = r18
                        if (r0 == 0) goto L1d
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "wrapper:"
                        r1.append(r0)
                        r1.append(r5)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "MsgLogger"
                        com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0, r1)
                    L1d:
                        r4 = r17
                        X.148X[] r0 = r4.LIZLLL
                        int r3 = r0.length
                        r2 = 0
                    L23:
                        if (r2 >= r3) goto La6
                        X.148X[] r0 = r4.LIZLLL
                        r0 = r0[r2]
                        r7 = 0
                        if (r0 == 0) goto La4
                        boolean r0 = r0.LIZIZ(r5)
                        java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                    L34:
                        java.lang.Boolean r0 = java.lang.Boolean.TRUE
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 != 0) goto L9b
                        if (r5 == 0) goto La2
                        com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg r0 = r5.b
                        if (r0 == 0) goto La2
                        java.lang.Integer r0 = r0.getCmd()
                    L46:
                        java.lang.String r9 = java.lang.String.valueOf(r0)
                        if (r5 == 0) goto La0
                        com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg r0 = r5.b
                        if (r0 == 0) goto La0
                        java.lang.String r8 = r0.toString()
                    L54:
                        com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer r0 = X.AnonymousClass1477.f4143m
                        if (r0 == 0) goto L9e
                        X.147B r0 = r0.LIZIZ
                        boolean r0 = r0 instanceof com.ss.android.ugc.aweme.feedliveshare.sync.notifier.OperatorSyncNotifier
                        r6 = 1
                        if (r0 != r6) goto L9e
                    L5f:
                        X.148X[] r0 = r4.LIZLLL
                        r0 = r0[r2]
                        if (r0 == 0) goto L6d
                        java.lang.Class r0 = r0.getClass()
                        java.lang.String r7 = r0.getSimpleName()
                    L6d:
                        java.lang.String r0 = "cmd"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        java.lang.String r10 = "xr_feed_share_msg_send_intercept"
                        com.ss.android.ugc.aweme.app.event.EventMapBuilder r1 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                        r1.appendParam(r0, r9)
                        java.lang.String r0 = "data"
                        r1.appendParam(r0, r8)
                        java.lang.String r0 = "is_operator"
                        r1.appendParam(r0, r6)
                        java.lang.String r0 = "reason"
                        r1.appendParam(r0, r7)
                        java.util.Map r11 = r1.builder()
                        java.lang.String r12 = "com.ss.android.ugc.aweme.feedliveshare.util.FlsMonitorHelper"
                        java.lang.String r13 = "com.ss.android.ugc.aweme.feedliveshare.util.FlsMonitorHelper"
                        java.lang.String r14 = "mobFeedShareMsgSendIntercept"
                        java.lang.String r15 = "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V"
                        java.lang.String r16 = "0"
                        com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r10, r11, r12, r13, r14, r15, r16)
                    L9b:
                        int r2 = r2 + 1
                        goto L23
                    L9e:
                        r6 = 0
                        goto L5f
                    La0:
                        r8 = r7
                        goto L54
                    La2:
                        r0 = r7
                        goto L46
                    La4:
                        r1 = r7
                        goto L34
                    La6:
                        X.147I r1 = r4.LIZ
                        if (r1 == 0) goto Laf
                        X.147c r0 = r4.LIZIZ
                        r1.LIZIZ(r0)
                    Laf:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C147J.LIZLLL(X.147c):void");
                }
            };
            c147i.LIZ = c147i2;
            C147I c147i3 = new C147I() { // from class: X.147F
                @Override // X.C147I
                public final Integer LIZ() {
                    return 1;
                }

                /* JADX WARN: Removed duplicated region for block: B:45:0x00ac  */
                @Override // X.C147I
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZJ(X.C202549147c r16) {
                    /*
                        r15 = this;
                        r0 = r16
                        super.LIZJ(r0)
                        if (r0 == 0) goto Lf0
                        com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg r2 = r0.c
                        if (r2 == 0) goto Lf0
                        java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Exception -> Le4
                        r4.<init>()     // Catch: java.lang.Exception -> Le4
                        java.util.concurrent.CopyOnWriteArrayList r0 = r2.getIds()     // Catch: java.lang.Exception -> Le4
                        if (r0 == 0) goto L2a
                        java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Exception -> Le4
                    L1a:
                        boolean r0 = r1.hasNext()     // Catch: java.lang.Exception -> Le4
                        if (r0 == 0) goto L2a
                        java.lang.Object r0 = r1.next()     // Catch: java.lang.Exception -> Le4
                        java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> Le4
                        r4.add(r0)     // Catch: java.lang.Exception -> Le4
                        goto L1a
                    L2a:
                        java.util.concurrent.CopyOnWriteArrayList r8 = r2.getExt()     // Catch: java.lang.Exception -> Le4
                        java.lang.Integer r0 = r2.getCmd()     // Catch: java.lang.Exception -> Le4
                        if (r0 == 0) goto Lf0
                        int r0 = r0.intValue()     // Catch: java.lang.Exception -> Le4
                        r3 = 1
                        if (r0 != r3) goto Lf0
                        boolean r0 = r4.isEmpty()     // Catch: java.lang.Exception -> Le4
                        if (r0 != 0) goto Lf0
                        int r2 = r4.size()     // Catch: java.lang.Exception -> Le4
                        r11 = 0
                        r1 = 0
                    L47:
                        if (r1 >= r2) goto Lf0
                        java.lang.Object r9 = r4.get(r1)     // Catch: java.lang.Exception -> Le4
                        java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Exception -> Le4
                        java.lang.String r6 = ":"
                        r5 = 0
                        if (r9 == 0) goto L7b
                        r0 = 2
                        boolean r0 = kotlin.text.StringsKt.contains$default(r9, r6, r11, r0, r5)     // Catch: java.lang.Exception -> Le4
                        if (r0 != r3) goto L7b
                        java.lang.String[] r10 = new java.lang.String[]{r6}     // Catch: java.lang.Exception -> Le4
                        r13 = 6
                        r14 = 0
                        r12 = r11
                        java.util.List r0 = kotlin.text.StringsKt.split$default(r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Exception -> Le4
                        int r0 = r0.size()     // Catch: java.lang.Exception -> Le4
                        if (r0 <= r3) goto L82
                        java.lang.String[] r10 = new java.lang.String[]{r6}     // Catch: java.lang.Exception -> Le4
                        r12 = r11
                        java.util.List r0 = kotlin.text.StringsKt.split$default(r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Exception -> Le4
                        java.lang.Object r9 = r0.get(r3)     // Catch: java.lang.Exception -> Le4
                        java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Exception -> Le4
                    L7b:
                        boolean r0 = android.text.TextUtils.isEmpty(r9)     // Catch: java.lang.Exception -> Le4
                        if (r0 != 0) goto Le0
                        goto L84
                    L82:
                        r9 = r5
                        goto L7b
                    L84:
                        if (r8 == 0) goto Lac
                        java.util.Iterator r7 = r8.iterator()     // Catch: java.lang.Exception -> Le4
                    L8a:
                        boolean r0 = r7.hasNext()     // Catch: java.lang.Exception -> Le4
                        if (r0 == 0) goto Lae
                        java.lang.Object r6 = r7.next()     // Catch: java.lang.Exception -> Le4
                        r0 = r6
                        com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo r0 = (com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo) r0     // Catch: java.lang.Exception -> Le4
                        java.lang.Long r0 = r0.getAweme_id()     // Catch: java.lang.Exception -> Le4
                        if (r0 == 0) goto La8
                        java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> Le4
                    La1:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)     // Catch: java.lang.Exception -> Le4
                        if (r0 == 0) goto L8a
                        goto Laa
                    La8:
                        r0 = r5
                        goto La1
                    Laa:
                        r5 = r6
                        goto Lae
                    Lac:
                        r7 = 0
                        goto Lb6
                    Lae:
                        com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo r5 = (com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo) r5     // Catch: java.lang.Exception -> Le4
                        if (r5 == 0) goto Lac
                        int r7 = r5.getAweme_type()     // Catch: java.lang.Exception -> Le4
                    Lb6:
                        java.lang.String r6 = "co_watch"
                        java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Le4
                        java.lang.String r0 = "pureAweId:"
                        r5.append(r0)     // Catch: java.lang.Exception -> Le4
                        r5.append(r9)     // Catch: java.lang.Exception -> Le4
                        java.lang.String r0 = ", awemeType:"
                        r5.append(r0)     // Catch: java.lang.Exception -> Le4
                        r5.append(r7)     // Catch: java.lang.Exception -> Le4
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)     // Catch: java.lang.Exception -> Le4
                        X.C147P.LIZ(r6, r0)     // Catch: java.lang.Exception -> Le4
                        X.1477 r0 = X.AnonymousClass1477.a     // Catch: java.lang.Exception -> Le4
                        X.1487 r0 = X.AnonymousClass1477.r     // Catch: java.lang.Exception -> Le4
                        if (r0 == 0) goto Le0
                        if (r9 != 0) goto Ldd
                        java.lang.String r9 = ""
                    Ldd:
                        r0.LIZJ(r7, r9)     // Catch: java.lang.Exception -> Le4
                    Le0:
                        int r1 = r1 + 1
                        goto L47
                    Le4:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.fee4.sy.ms.ha.pla96"
                        java.lang.String r2 = "hrec1ms"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    Lf0:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C147F.LIZJ(X.147c):void");
                }
            };
            c147i2.LIZ = c147i3;
            C147I c147i4 = new C147I() { // from class: X.147X
                @Override // X.C147I
                public final Integer LIZ() {
                    return 3;
                }

                @Override // X.C147I
                public final void LIZJ(C202549147c c202549147c) {
                    Msg msg;
                    if (C148D.LIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("wrapper:");
                        sb.append(c202549147c);
                        IMLog.i("MsgLogger", StringBuilderCache.release(sb));
                    }
                    super.LIZJ(c202549147c);
                    AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                    C147S c147s = AnonymousClass1477.e;
                    if (c147s != null) {
                        msg = (Msg) c147s.LIZ(Msg.class);
                        if (msg != null) {
                            msg.setCmd(-11);
                        }
                    } else {
                        msg = null;
                    }
                    C147C c147c = AnonymousClass1477.f;
                    if (c147c != null) {
                        c147c.LIZ(msg);
                    }
                }
            };
            c147i3.LIZ = c147i4;
            C147I c147i5 = new C147I() { // from class: X.148G
                @Override // X.C147I
                public final Integer LIZ() {
                    return 2;
                }
            };
            c147i4.LIZ = c147i5;
            C147I c147i6 = new C147I() { // from class: X.148F
                @Override // X.C147I
                public final Integer LIZ() {
                    return 1001;
                }
            };
            c147i5.LIZ = c147i6;
            C147I c147i7 = new C147I() { // from class: X.148E
                @Override // X.C147I
                public final Integer LIZ() {
                    return 1002;
                }
            };
            c147i6.LIZ = c147i7;
            C147I c147i8 = new C147I() { // from class: X.148I
                @Override // X.C147I
                public final Integer LIZ() {
                    return 5;
                }
            };
            c147i7.LIZ = c147i8;
            C147I c147i9 = new C147I() { // from class: X.148J
                @Override // X.C147I
                public final Integer LIZ() {
                    return 4;
                }
            };
            c147i8.LIZ = c147i9;
            C147I c147i10 = new C147I() { // from class: X.148H
                @Override // X.C147I
                public final Integer LIZ() {
                    return 6;
                }
            };
            c147i9.LIZ = c147i10;
            C147I c147i11 = new C147I() { // from class: X.148K
                @Override // X.C147I
                public final Integer LIZ() {
                    return 8;
                }
            };
            c147i10.LIZ = c147i11;
            c147i11.LIZ = new C147I() { // from class: X.148L
                @Override // X.C147I
                public final Integer LIZ() {
                    return 7;
                }
            };
        }
    };
    public final Map<Integer, CopyOnWriteArrayList<C148S>> g = new LinkedHashMap();

    public final void LIZ(final Msg msg) {
        if (msg == null) {
            return;
        }
        IMLog.i("notifyBizListeners");
        TransmitHandler transmitHandler = this.b;
        if (transmitHandler != null) {
            transmitHandler.post(new Runnable() { // from class: X.147W
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) this.a.g).get(msg.getCmd());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("listener: ");
                    sb.append(copyOnWriteArrayList);
                    IMLog.i(StringBuilderCache.release(sb));
                    if (copyOnWriteArrayList != null) {
                        Msg msg2 = msg;
                        Iterator it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            ((C148S) it.next()).LJII(msg2);
                        }
                    }
                    AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                    C147S c147s = AnonymousClass1477.e;
                    if (c147s != null) {
                        c147s.LIZJ(msg);
                    }
                }
            });
        }
    }

    public final void LIZLLL(Msg msg) {
        msg.setFeedUpdateTs(Long.valueOf(C147Q.LIZLLL));
        msg.setVideoUpdateTs(Long.valueOf(C147Q.LJ));
        msg.setOperateTs(Long.valueOf(C147Q.LJFF));
        LIZIZ(1, msg);
    }

    public final void LJ(C148S c148s) {
        if (c148s == null) {
            return;
        }
        Iterator it = ((LinkedHashMap) this.g).entrySet().iterator();
        while (it.hasNext()) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((Map.Entry) it.next()).getValue();
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.remove(c148s);
            }
        }
    }

    public final void LIZJ(int i, C148S c148s) {
        if (c148s == null) {
            return;
        }
        CopyOnWriteArrayList<C148S> copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) this.g).get(Integer.valueOf(i));
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        }
        if (copyOnWriteArrayList.contains(c148s)) {
            return;
        }
        copyOnWriteArrayList.add(c148s);
        this.g.put(Integer.valueOf(i), copyOnWriteArrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r13, com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg r14) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C147C.LIZIZ(int, com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg):void");
    }
}
