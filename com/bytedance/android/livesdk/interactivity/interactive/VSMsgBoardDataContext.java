package com.bytedance.android.livesdk.interactivity.interactive;

import X.C1606420rnR;
import X.C1627510sLS;
import X.C1756906nc;
import X.C1943407cb;
import X.C951570alE;
import X.InterfaceC1162704Zy;
import X.InterfaceC1607800rpf;
import X.InterfaceC1702406ep;
import X.InterfaceC1753706n6;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.live.datacontext.ConstantKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public final class VSMsgBoardDataContext extends C1627510sLS implements InterfaceC1607800rpf {
    public static final /* synthetic */ KProperty<Object>[] o;
    public String g;
    public List<String> h;
    public IRoom i;
    public Episode j;
    public boolean k;
    public boolean n;
    public final C951570alE b = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE d = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE e = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE f = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public Set<String> f6620m = new LinkedHashSet();

    @Override // X.InterfaceC1607800rpf
    public final void Gz0() {
    }

    @Override // X.InterfaceC1607800rpf
    public final void Ps() {
    }

    @Override // X.InterfaceC1607800rpf
    public final String Se0() {
        return this.g;
    }

    @Override // X.InterfaceC1607800rpf
    public final Episode getEpisode() {
        return this.j;
    }

    @Override // X.InterfaceC1607800rpf
    public final IRoom getRoom() {
        return this.i;
    }

    @Override // X.InterfaceC1607800rpf
    public final boolean mZ0() {
        return this.n;
    }

    @Override // X.InterfaceC1607800rpf
    public final Set<String> mh1() {
        return this.f6620m;
    }

    @Override // X.InterfaceC1607800rpf
    public final List<String> n31() {
        return this.h;
    }

    @Override // X.InterfaceC1607800rpf
    public final String yg0() {
        return this.l;
    }

    @Override // X.InterfaceC1607800rpf
    public final InterfaceC1162704Zy<String> C00() {
        return (InterfaceC1162704Zy) this.d.LIZ(this, o[2]);
    }

    @Override // X.InterfaceC1607800rpf
    public final InterfaceC1702406ep<C1943407cb> aZ() {
        return (InterfaceC1702406ep) this.f.LIZ(this, o[4]);
    }

    @Override // X.InterfaceC1607800rpf
    public final InterfaceC1702406ep<String> getExtra() {
        return (InterfaceC1702406ep) this.e.LIZ(this, o[3]);
    }

    public final void Zk1() {
        boolean z;
        ReplayDataContext replayDataContextLJFF;
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        if (interfaceC1753706n6LIZJ != null && (replayDataContextLJFF = interfaceC1753706n6LIZJ.LJFF(null)) != null && replayDataContextLJFF.sl1() != null) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(VSMsgBoardDataContext.class, "draft", "getDraft()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(VSMsgBoardDataContext.class, "inputPanelConfig", "getInputPanelConfig()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(VSMsgBoardDataContext.class, "commentLikeRelation", "getCommentLikeRelation()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(VSMsgBoardDataContext.class, MiPushMessage.KEY_EXTRA, "getExtra()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(VSMsgBoardDataContext.class, "commentListDataSyncModel", "getCommentListDataSyncModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c2  */
    @Override // X.InterfaceC1607800rpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<java.lang.String> et() throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            r11 = this;
            r11.Zk1()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r0 = "paid_live_type"
            r3 = 5
            r5.put(r0, r3)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r11.i
            r8 = 0
            if (r0 == 0) goto Lc5
            com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo r0 = r0.getEpisodeExtra()
            if (r0 == 0) goto Lc5
            java.util.Map r1 = r0.getPrivilegeInfo()
            if (r1 == 0) goto Lc5
            java.lang.String r0 = "5"
            java.lang.Object r0 = r1.get(r0)
            X.09tE r0 = (X.C2556109tE) r0
            if (r0 == 0) goto Lc5
            long r3 = r0.a
        L31:
            java.lang.String r0 = "entity_id"
            r5.put(r0, r3)
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r5)
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.add(r1)
            X.06it r1 = X.AnonymousClass0701.LJIILIIL()
            java.lang.Class<com.bytedance.android.livesdk.interactivity.interactive.IVSMessageBoardApi> r0 = com.bytedance.android.livesdk.interactivity.interactive.IVSMessageBoardApi.class
            java.lang.Object r3 = r1.getService(r0)
            com.bytedance.android.livesdk.interactivity.interactive.IVSMessageBoardApi r3 = (com.bytedance.android.livesdk.interactivity.interactive.IVSMessageBoardApi) r3
            boolean r0 = r11.k
            if (r0 == 0) goto Lad
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = r11.j
            if (r0 == 0) goto Lc2
            com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo r0 = r0.episodeBasicInfo
            if (r0 == 0) goto Lc2
            long r4 = r0.getOriginEpisodeId()
        L5e:
            X.073m r0 = X.C1696306dq.LIZ()
            if (r0 == 0) goto Laa
            java.lang.String r0 = r0.getCurrentUserId()
            if (r0 == 0) goto Laa
            long r6 = java.lang.Long.parseLong(r0)
        L6e:
            boolean r0 = r11.k
            if (r0 == 0) goto La1
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = r11.j
            if (r0 == 0) goto L78
            long r8 = r0.roomId
        L78:
            com.google.gson.Gson r0 = com.bytedance.android.live.GsonHelper.get()
            java.lang.String r10 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r2)
            java.lang.String r0 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            io.reactivex.Observable r3 = r3.getInteractDressInfo(r4, r6, r8, r10)
            kotlin.jvm.internal.ALambdaS887S0100000_3 r2 = new kotlin.jvm.internal.ALambdaS887S0100000_3
            r0 = 781(0x30d, float:1.094E-42)
            r2.<init>(r11, r0)
            Y.AFunctionS439S0100000_3 r1 = new Y.AFunctionS439S0100000_3
            r0 = 30
            r1.<init>(r2, r0)
            io.reactivex.Observable r1 = r3.map(r1)
            java.lang.String r0 = "map(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        La1:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r11.i
            if (r0 == 0) goto L78
            long r8 = r0.getRoomId()
            goto L78
        Laa:
            r6 = 0
            goto L6e
        Lad:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r11.i
            if (r0 == 0) goto Lc2
            com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo r0 = r0.getEpisodeExtra()
            if (r0 == 0) goto Lc2
            java.lang.Long r0 = r0.getId()
            if (r0 == 0) goto Lc2
            long r4 = r0.longValue()
            goto L5e
        Lc2:
            r4 = 0
            goto L5e
        Lc5:
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r1 = r11.j
            if (r1 == 0) goto Le9
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode> r0 = com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode.class
            X.17yn r0 = r1.castToOrNull(r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode r0 = (com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode) r0
            if (r0 == 0) goto Le9
            java.util.Map r1 = r0.getPrivilegeInfo()
            if (r1 == 0) goto Le9
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r1.get(r0)
            X.09tE r0 = (X.C2556109tE) r0
            if (r0 == 0) goto Le9
            long r3 = r0.a
            goto L31
        Le9:
            r3 = 0
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.interactive.VSMsgBoardDataContext.et():io.reactivex.Observable");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0090  */
    @Override // X.InterfaceC1607800rpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<java.util.List<java.lang.String>> iW0() {
        /*
            r9 = this;
            r9.Zk1()
            X.073m r0 = X.C1696306dq.LIZ()
            boolean r0 = r0.isLogin()
            if (r0 != 0) goto Lf
            r0 = 0
            return r0
        Lf:
            X.06it r1 = X.AnonymousClass0701.LJIILIIL()
            java.lang.Class<com.bytedance.android.livesdk.interactivity.interactive.IVSMessageBoardApi> r0 = com.bytedance.android.livesdk.interactivity.interactive.IVSMessageBoardApi.class
            java.lang.Object r3 = r1.getService(r0)
            com.bytedance.android.livesdk.interactivity.interactive.IVSMessageBoardApi r3 = (com.bytedance.android.livesdk.interactivity.interactive.IVSMessageBoardApi) r3
            boolean r0 = r9.k
            r6 = 0
            if (r0 == 0) goto L87
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = r9.j
            if (r0 == 0) goto L90
            long r4 = r0.roomId
        L27:
            boolean r0 = r9.k
            if (r0 == 0) goto L72
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = r9.j
            if (r0 == 0) goto L37
            com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo r0 = r0.episodeBasicInfo
            if (r0 == 0) goto L37
            long r6 = r0.getOriginEpisodeId()
        L37:
            boolean r0 = r9.k
            java.lang.String r2 = "0"
            if (r0 == 0) goto L67
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r1 = r9.j
            if (r1 == 0) goto L51
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode> r0 = com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode.class
            X.17yn r0 = r1.castToOrNull(r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode r0 = (com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode) r0
            if (r0 == 0) goto L51
            java.lang.String r8 = X.C1708306fm.LIZ(r0)
            if (r8 != 0) goto L52
        L51:
            r8 = r2
        L52:
            io.reactivex.Observable r3 = r3.getSelfComment(r4, r6, r8)
            com.bytedance.android.livesdk.interactivity.interactive.VSMsgBoardDataContext$getMessageBoardSelfComment$1 r2 = new com.bytedance.android.livesdk.interactivity.interactive.VSMsgBoardDataContext$getMessageBoardSelfComment$1
            r2.<init>()
            Y.AFunctionS439S0100000_3 r1 = new Y.AFunctionS439S0100000_3
            r0 = 30
            r1.<init>(r2, r0)
            io.reactivex.Observable r0 = r3.map(r1)
            return r0
        L67:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r9.i
            if (r0 == 0) goto L51
            java.lang.String r8 = r0.getAnchorId()
            if (r8 != 0) goto L52
            goto L51
        L72:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r9.i
            if (r0 == 0) goto L37
            com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo r0 = r0.getEpisodeExtra()
            if (r0 == 0) goto L37
            java.lang.Long r0 = r0.getId()
            if (r0 == 0) goto L37
            long r6 = r0.longValue()
            goto L37
        L87:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r9.i
            if (r0 == 0) goto L90
            long r4 = r0.getRoomId()
            goto L27
        L90:
            r4 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.interactive.VSMsgBoardDataContext.iW0():io.reactivex.Observable");
    }
}
