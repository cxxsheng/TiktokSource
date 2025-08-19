package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdk.landscapeslide.MatchMode;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Ar8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279790Ar8 extends C1627510sLS {
    public static final C1138404Qp h;
    public static final /* synthetic */ KProperty<Object>[] i;
    public static String j;
    public static final List<C279820ArB> k;
    public final InterfaceC272870Afy b;
    public final InterfaceC279540Aqj c;
    public final long d;
    public final C951570alE e;
    public final C951570alE f;
    public long g;

    @JvmStatic
    public static final boolean gl1() {
        h.getClass();
        return C1138404Qp.LIZIZ();
    }

    public final InterfaceC1162204Zt<Boolean> el1() {
        return (InterfaceC1162204Zt) this.f.LIZ(this, i[1]);
    }

    public final InterfaceC1162204Zt<Boolean> fl1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, i[0]);
    }

    public final int cl1() {
        int currentIndex = this.c.getCurrentIndex() - this.b.LJ();
        if (currentIndex <= 0) {
            return 0;
        }
        return currentIndex;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List<X.0ArB>] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    static {
        ?? ListOf;
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C279790Ar8.class, "isDataReady", "isDataReady()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C279790Ar8.class, "isDataEmpty", "isDataEmpty()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        h = new C1138404Qp();
        j = "LiveLandSlideContext";
        if (LiveLandscapeSlideConfig.isSettingExtEnable()) {
            ListOf = new ArrayList();
            Iterator it = LiveLandscapeSlideConfig.getSupportEntrances().iterator();
            while (it.hasNext()) {
                ListOf.add(new C279820ArB((String) it.next(), MatchMode.EQUALS));
            }
        } else {
            MatchMode matchMode = MatchMode.EQUALS;
            ListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C279820ArB[]{new C279820ArB("homepage_hot_live_cell", matchMode), new C279820ArB("homepage_hot_video_head", matchMode)});
        }
        k = ListOf;
    }

    public final boolean al1(int i2) {
        int iCl1 = cl1();
        if (iCl1 < 0 || (this.b.LJII() + 1) - iCl1 > i2) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void hl1(Fragment fragment) {
        h.getClass();
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveLandSlideContext");
        sb.append(fragment.hashCode());
        j = StringBuilderCache.release(sb);
    }

    public final boolean bl1(float f) {
        h.getClass();
        if (!C1138404Qp.LIZIZ()) {
            return false;
        }
        if ((f <= 0.0f || this.c.getCurrentIndex() > this.b.LJ()) && (f >= 0.0f || cl1() < (this.b.LJII() + 1) - 1)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final Pair<C279790Ar8, Disposable> dl1(InterfaceC272870Afy listProvider, InterfaceC279540Aqj listHelper) {
        h.getClass();
        Intrinsics.checkNotNullParameter(listProvider, "listProvider");
        Intrinsics.checkNotNullParameter(listHelper, "listHelper");
        return C183P.LIZ(new ALambdaS531S0200000_6(listProvider, listHelper, 49));
    }

    public C279790Ar8(InterfaceC272870Afy listProvider, InterfaceC279540Aqj listHelper) {
        Intrinsics.checkNotNullParameter(listProvider, "listProvider");
        Intrinsics.checkNotNullParameter(listHelper, "listHelper");
        this.b = listProvider;
        this.c = listHelper;
        C183Q.LIZ(j, this);
        this.d = listHelper.LIZIZ();
        Boolean bool = Boolean.FALSE;
        this.e = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00db, code lost:
    
        if (com.bytedance.android.live.core.utils.LiveGameNewTagAbUtil.isGameRoom(r1) == false) goto L31;
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean Zk1(java.lang.String r7, java.lang.String r8) {
        /*
            X.04Qp r0 = X.C279790Ar8.h
            r0.getClass()
            java.lang.String r0 = "enterMerge"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r7)
            r2 = 95
            r0.append(r2)
            r0.append(r8)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.util.List<X.0ArB> r0 = X.C279790Ar8.k
            boolean r0 = X.C279830ArC.LIZ(r1, r0)
            java.lang.String r3 = "LiveLandSlideContext"
            r6 = 0
            if (r0 != 0) goto L47
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "not support source "
            r1.append(r0)
            r1.append(r7)
            r1.append(r2)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C279780Ar7.LIZJ(r0, r3)
        L46:
            return r6
        L47:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "support source "
            r1.append(r0)
            r1.append(r7)
            r1.append(r2)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C279780Ar7.LIZJ(r0, r3)
            boolean r0 = com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig.isSettingExtEnable()
            r1 = 0
            r4 = 0
            r5 = 1
            if (r0 == 0) goto L8f
            X.04YF r0 = com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext.y8
            r0.getClass()
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r0 = X.C04YF.LIZ(r1, r4)
            if (r0 == 0) goto L81
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L81
            java.lang.Object r4 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r4 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r4
        L81:
            java.lang.String r0 = "init"
            boolean r0 = X.C279780Ar7.LIZIZ(r4, r0)
            if (r0 != 0) goto Lde
            java.lang.String r0 = "extension is not horizontal live"
            X.C279780Ar7.LIZJ(r0, r3)
            return r6
        L8f:
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r0 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r0
            if (r0 == 0) goto Ld6
            X.0rPs r0 = r0.getRoomDataContext(r4, r1)
            if (r0 == 0) goto Ld6
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto Ld6
            java.lang.Object r1 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r1
            if (r1 == 0) goto Ld7
            boolean r0 = r1.isMergeVSRoom()
            if (r0 != r5) goto Ld7
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "room is VS stream room roomid "
            r2.append(r0)
            if (r1 == 0) goto Lc6
            long r0 = r1.getId()
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
        Lc6:
            r2.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
        Ld0:
            java.lang.String r0 = "is not game live"
            X.C279780Ar7.LIZJ(r0, r3)
            return r6
        Ld6:
            r1 = r4
        Ld7:
            boolean r0 = com.bytedance.android.live.core.utils.LiveGameNewTagAbUtil.isGameRoom(r1)
            if (r0 != 0) goto Lde
            goto Ld0
        Lde:
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZ()
            if (r0 != 0) goto L46
            X.0Ar8 r0 = X.C1138404Qp.LIZ()
            if (r0 != 0) goto L46
            r6 = 1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C279790Ar8.Zk1(java.lang.String, java.lang.String):boolean");
    }
}
