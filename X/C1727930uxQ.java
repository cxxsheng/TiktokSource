package X;

import Y.ACallableS421S0100000_34;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import bolts.Task;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.enter.ChatRoomEnterAction;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.utils.ImMainProcessProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uxQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727930uxQ {
    public final Context LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final IMAdLog LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final Bundle LJIIJJI;
    public final String LJIIL;
    public IMUser LJIILIIL;
    public C162X LJIILJJIL;
    public boolean LJIILL;

    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1727930uxQ.LIZ():void");
    }

    public final void LIZIZ() {
        String str = this.LJIIIIZZ;
        ChatRoomEnterType chatRoomEnterType = ChatRoomEnterType.TypeGroup;
        if (Intrinsics.areEqual(str, chatRoomEnterType.getValue())) {
            C0LKR c0lkr = new C0LKR(chatRoomEnterType.getIntValue());
            c0lkr.LIZLLL = this.LJIIIZ;
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            if (this.LJII != null) {
                businessExtra.setNeedHalfScreen(true);
            }
            c0lkr.LJIIIIZZ = businessExtra;
            String str2 = this.LJIIJ;
            if (str2 != null) {
                c0lkr.LJI = str2;
            }
            LIZJ(this.LIZ, c0lkr.LIZ(), this.LIZJ);
            return;
        }
        String str3 = this.LIZLLL;
        if (str3 != null && str3.length() != 0) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1850430y90 profile = platformAbility.getProfile();
            final Looper looperLIZ = C558860LpB.LIZ();
            TransmitHandler transmitHandler = new TransmitHandler(looperLIZ) { // from class: X.0Lxy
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
                    User userLJI;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Object obj = msg.obj;
                    if (obj != null && !(obj instanceof Exception)) {
                        PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                        if (platformAbility2.getProfile().LJI(obj) != null && (userLJI = platformAbility2.getProfile().LJI(obj)) != null) {
                            C1727930uxQ c1727930uxQ = this.r;
                            IMUser iMUserFromUser = IMUser.Companion.fromUser(userLJI);
                            synchronized (c1727930uxQ) {
                                c1727930uxQ.LJIILIIL = iMUserFromUser;
                                c1727930uxQ.LIZ();
                            }
                        }
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "OpenChatExt$OpenChatTask_startGetUserInfo");
            String str4 = this.LIZLLL;
            String str5 = this.LJ;
            platformAbility.getProfile().LJJ();
            profile.LJJIJL(transmitHandler, str4, str5, 0);
            if (!platformAbility.getMap().LIZ()) {
                synchronized (this) {
                    this.LJIILJJIL = null;
                    this.LJIILL = true;
                    LIZ();
                }
                return;
            }
            Task.call(new ACallableS421S0100000_34(this, 48), ImThreadManager.LIZ());
        }
    }

    public final void LIZJ(Context context, EnterChatParamsV2 params, String str) {
        if (!C710302jC.LIZIZ()) {
            Intrinsics.checkNotNullParameter(params, "params");
            String strLIZ = C710302jC.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("crossing Process start chat, process is : ");
            sb.append(strLIZ);
            IMLog.i("ImMainProcessProxyService", StringBuilderCache.release(sb));
            C1848800y6N.LJJIZ(strLIZ, "startChat(1)");
            ApplicationUtil applicationUtil = ApplicationUtil.INSTANCE;
            Intent intent = new Intent(applicationUtil.getApplication(), (Class<?>) ImMainProcessProxyService.class);
            intent.putExtra("params", params);
            intent.putExtra("target", "chat");
            applicationUtil.getApplication().startService(intent);
            return;
        }
        ChatRoomEnterAction.Companion.getClass();
        C1727680ux1.LIZJ(context, params, null);
        ImPerfMonitor.LJIILJJIL(this.LIZIZ, params, str);
    }

    public C1727930uxQ(Context ctx, long j, String from, String str, String str2, String str3, IMAdLog iMAdLog, String str4, String str5, String str6, String str7, Bundle bundle, String str8) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = ctx;
        this.LIZIZ = j;
        this.LIZJ = from;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = iMAdLog;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = str7;
        this.LJIIJJI = bundle;
        this.LJIIL = str8;
    }
}
