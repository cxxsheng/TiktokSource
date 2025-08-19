package X;

import X.C1D4Z;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager;
import com.ss.android.ugc.aweme.familiar.notice.FTDShowResult;
import com.ss.android.ugc.aweme.familiar.notice.FTDSimpleUser;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D48, reason: invalid class name */
/* loaded from: classes44.dex */
public abstract class C1D48<DATA extends C1D4Z> extends C1D4F<DATA> {
    public String LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public List<String> LJFF;
    public final long LJI;
    public FTDSimpleUser LJII;
    public long LJIIIIZZ;

    public abstract void LJFF();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1D48(C2254101D4j mobHelper, FTDHandlerManager processor) {
        super(mobHelper, processor);
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJFF = new ArrayList();
        this.LJI = 500L;
    }

    public static void LIZLLL(C1D48 c1d48, String type) {
        Boolean boolValueOf;
        InterfaceC2253951D3u interfaceC2253951D3uLIZ;
        c1d48.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideAvatar: type = ");
        sb.append(type);
        sb.append(",anim = ");
        sb.append(true);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1D4H.LIZLLL(c1d48, msg);
        String str = c1d48.LIZJ;
        if (c1d48.LIZLLL.length() > 0) {
            C2254101D4j c2254101D4j = c1d48.LIZ;
            String toUserId = c1d48.LIZLLL;
            c2254101D4j.getClass();
            Intrinsics.checkNotNullParameter(toUserId, "toUserId");
            C2254131D4m.LIZ.getClass();
            C2254131D4m.LJIIIIZZ(toUserId, type);
        }
        InterfaceC2253951D3u interfaceC2253951D3uLIZ2 = C1D4F.LIZ();
        if (interfaceC2253951D3uLIZ2 != null) {
            boolValueOf = Boolean.valueOf(interfaceC2253951D3uLIZ2.QU());
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf) && (interfaceC2253951D3uLIZ = C1D4F.LIZ()) != null) {
            interfaceC2253951D3uLIZ.sO(false, null, "familiar_new_update_number_dot", null, true);
        }
        boolean z = !Intrinsics.areEqual(type, "dedup");
        c1d48.LIZJ = "";
        c1d48.LIZLLL = "";
        if (z) {
            c1d48.LJII = null;
        }
        C1D4H.LIZLLL(c1d48, "hideAvatar: clear cache");
        c1d48.LIZIZ.LJIIIZ(type, str);
    }

    public final void LJ(final FTDSimpleUser user, final String componentId, final boolean z, Function1<? super FTDShowResult, Unit> function1) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        String uid = user.getUid();
        String str = "";
        if (uid == null) {
            uid = "";
        }
        this.LIZLLL = uid;
        this.LJFF.remove(uid);
        this.LJFF.add(uid);
        String itemId = user.getItemId();
        if (itemId != null) {
            str = itemId;
        }
        this.LIZJ = str;
        this.LJIIIIZZ = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show internal currentUid = ");
        sb.append(this.LIZLLL);
        sb.append(" currentAid = ");
        sb.append(this.LIZJ);
        sb.append(" lastAvatarShowMillis = ");
        sb.append(this.LJIIIIZZ);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1D4H.LIZLLL(this, msg);
        if (function1 == null) {
            this.LIZIZ.LJIIJ();
        } else {
            function1.invoke(FTDShowResult.AVATAR_SUCCESS);
        }
        FamiliarFeedCommonExtensionsKt.LIZJ(new Runnable(this) { // from class: X.1D4E
            public CallbackRunnable _d_p;
            public final /* synthetic */ C1D48<DATA> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z2;
                C1D48<DATA> c1d48 = this.a;
                FTDSimpleUser user2 = user;
                String componentId2 = componentId;
                boolean z3 = z;
                c1d48.getClass();
                Intrinsics.checkNotNullParameter(user2, "user");
                Intrinsics.checkNotNullParameter(componentId2, "componentId");
                String uid2 = user2.getUid();
                if (uid2 != null && !uid2.equals(c1d48.LIZLLL)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    C1D4H.LIZLLL(c1d48, "not same user, may be tab switch return");
                    return;
                }
                if (z3 && C1D4H.LIZJ()) {
                    C1D4H.LIZLLL(c1d48, "isUnderFamiliar return");
                    return;
                }
                InterfaceC2253951D3u interfaceC2253951D3uLIZ = C1D4F.LIZ();
                if (interfaceC2253951D3uLIZ == null) {
                    return;
                }
                interfaceC2253951D3uLIZ.sO(true, user2, componentId2, new ALambdaS932S0100000_48(c1d48, (C1D48<C1D4Z>) 88), true);
            }
        }, this.LJI);
    }
}
