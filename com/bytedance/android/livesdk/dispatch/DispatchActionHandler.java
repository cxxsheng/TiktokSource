package com.bytedance.android.livesdk.dispatch;

import X.C04YG;
import X.C1627510sLS;
import X.C1770306pm;
import X.C18B2;
import X.C1952307e2;
import X.InterfaceC1702406ep;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.dispatch.handler.GeneralPathDispatchHandler;
import com.bytedance.android.livesdk.dispatch.utils.DispatchLogUtil;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes34.dex */
public final class DispatchActionHandler implements IBaseCallbackSchemaHandler<C1770306pm, String> {
    public final String LIVE_GENERAL_WAY = "webcast_dispatch";
    public final String TAG = "DispatchActionHandler";
    public final Lazy isDebug$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(289));
    public final String SlardarErrorTag = "DispatchInvokeException";

    public final String getLIVE_GENERAL_WAY() {
        return this.LIVE_GENERAL_WAY;
    }

    public final String getSlardarErrorTag() {
        return this.SlardarErrorTag;
    }

    public final String getTAG() {
        return this.TAG;
    }

    private final boolean isDebug() {
        return ((Boolean) this.isDebug$delegate.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri == null || (host = uri.getHost()) == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.startsWith$default(host, this.LIVE_GENERAL_WAY, false, 2, null);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler, com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C1770306pm c1770306pm) {
        return IBaseCallbackSchemaHandler.DefaultImpls.handle(this, context, c1770306pm);
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.07e3] */
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler
    public Boolean handle(Context context, C1770306pm model, IBaseCallbackSchemaHandler.SchemaCallback<String> schemaCallback) throws Exception {
        C1627510sLS value;
        C18B2 c18b2;
        InterfaceC1702406ep<C1627510sLS> interfaceC1702406epAl1;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.getUri() == null) {
            return Boolean.FALSE;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epAl1 = roomContextLIZLLL.Al1()) != null) {
            value = interfaceC1702406epAl1.getValue();
        } else {
            value = null;
        }
        if (value instanceof C18B2) {
            c18b2 = (C18B2) value;
        } else {
            c18b2 = null;
        }
        if (c18b2 == null) {
            c18b2 = new C18B2();
        }
        if (!c18b2.e) {
            c18b2.Zk1();
        }
        try {
            Uri uri = model.getUri();
            Intrinsics.checkNotNull(uri);
            C1952307e2 c1952307e2 = new C1952307e2(uri);
            c1952307e2.LIZ();
            Lazy lazy = DispatchLogUtil.LIZ;
            DispatchLogUtil.LJ(2, c1952307e2.LIZIZ, c1952307e2.LIZJ, c18b2);
            new Object() { // from class: X.07e3
                public final List<InterfaceC1952507e4> LIZ;

                {
                    ArrayList arrayList = new ArrayList();
                    this.LIZ = arrayList;
                    arrayList.add(new GeneralPathDispatchHandler());
                }

                public final void LIZ(C1952307e2 card, IBaseCallbackSchemaHandler.SchemaCallback schemaCallback2, C18B2 dispatchContext) {
                    Object next;
                    Intrinsics.checkNotNullParameter(card, "card");
                    Intrinsics.checkNotNullParameter(dispatchContext, "dispatchContext");
                    Iterator it = ((ArrayList) this.LIZ).iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        ((InterfaceC1952507e4) next).LIZ(card);
                    } else {
                        next = null;
                    }
                    InterfaceC1952507e4 interfaceC1952507e4 = (InterfaceC1952507e4) next;
                    if (interfaceC1952507e4 != null) {
                        interfaceC1952507e4.LIZIZ(card, schemaCallback2, dispatchContext);
                    }
                }
            }.LIZ(c1952307e2, schemaCallback, c18b2);
            return Boolean.TRUE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dis6.dis29", "h", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy2 = DispatchLogUtil.LIZ;
            DispatchLogUtil.LJFF(100, String.valueOf(model.getUri()), null);
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception is ");
            sb.append(e);
            ALogger.e(str, StringBuilderCache.release(sb));
            String str2 = this.SlardarErrorTag;
            SafetyGuard.ensureNotReachHere(str2, str2, e);
            if (!isDebug()) {
                return Boolean.FALSE;
            }
            throw e;
        }
    }
}
