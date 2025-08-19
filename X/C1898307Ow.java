package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Ow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1898307Ow extends RecyclerView.Adapter<C1898407Ox> implements InterfaceC1898607Oz {
    public final DataCenter a;
    public final ITabView.Scene b;
    public final Function0<Unit> c;
    public final List<VSLinkedRoomNode> d;

    @Override // X.InterfaceC1898607Oz
    public final Function0<Unit> LJIIIZ() {
        return this.c;
    }

    @Override // X.InterfaceC1898607Oz
    public final DataCenter getDataCenter() {
        return this.a;
    }

    @Override // X.InterfaceC1898607Oz
    public final ITabView.Scene getScene() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // X.InterfaceC1898607Oz
    public final long[] LLJJ() {
        List<VSLinkedRoomNode> list = this.d;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<VSLinkedRoomNode> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(it.next().getRoomId()));
        }
        return CollectionsKt___CollectionsKt.toLongArray(arrayList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.getClass();
    }

    public final void LLLLJI(final List<VSLinkedRoomNode> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        final List<VSLinkedRoomNode> list = this.d;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list, newList) { // from class: X.07Oy
            public final List<VSLinkedRoomNode> a;
            public final List<VSLinkedRoomNode> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(list, "oldList");
                Intrinsics.checkNotNullParameter(newList, "newList");
                this.a = list;
                this.b = newList;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                if (this.a.get(i).getRoomId() == this.b.get(i2).getRoomId()) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
            
                if (r1.equalsOnlyUri(r0) == false) goto L15;
             */
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean areContentsTheSame(int r9, int r10) {
                /*
                    r8 = this;
                    java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode> r0 = r8.a
                    java.lang.Object r5 = r0.get(r9)
                    com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode r5 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode) r5
                    java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode> r0 = r8.b
                    java.lang.Object r4 = r0.get(r10)
                    com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode r4 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode) r4
                    long r6 = r5.getRoomId()
                    long r1 = r4.getRoomId()
                    int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                    r3 = 0
                    if (r0 != 0) goto L48
                    java.lang.String r1 = r5.getTitle()
                    java.lang.String r0 = r4.getTitle()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L48
                    com.bytedance.android.live.base.model.user.IBaseUser r0 = r5.getOwner()
                    r2 = 1
                    if (r0 == 0) goto L4b
                    com.bytedance.android.live.api.IImageModel r1 = r0.getAvatarMedium()
                    if (r1 == 0) goto L4b
                    com.bytedance.android.live.base.model.user.IBaseUser r0 = r4.getOwner()
                    if (r0 == 0) goto L49
                    com.bytedance.android.live.api.IImageModel r0 = r0.getAvatarMedium()
                L42:
                    boolean r0 = r1.equalsOnlyUri(r0)
                    if (r0 != 0) goto L4b
                L48:
                    return r3
                L49:
                    r0 = 0
                    goto L42
                L4b:
                    com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = r5.getEpisodeExtra()
                    if (r0 != 0) goto L58
                    com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = r4.getEpisodeExtra()
                    if (r0 == 0) goto L58
                    return r3
                L58:
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1898507Oy.areContentsTheSame(int, int):boolean");
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object getChangePayload(int r8, int r9) {
                /*
                    r7 = this;
                    java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode> r0 = r7.a
                    java.lang.Object r4 = r0.get(r8)
                    com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode r4 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode) r4
                    java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode> r0 = r7.b
                    java.lang.Object r3 = r0.get(r9)
                    com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode r3 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode) r3
                    long r5 = r4.getRoomId()
                    long r1 = r3.getRoomId()
                    int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                    r2 = 0
                    if (r0 != 0) goto L47
                    java.lang.String r1 = r4.getTitle()
                    java.lang.String r0 = r3.getTitle()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L47
                    com.bytedance.android.live.base.model.user.IBaseUser r0 = r4.getOwner()
                    if (r0 == 0) goto L4a
                    com.bytedance.android.live.api.IImageModel r1 = r0.getAvatarMedium()
                    if (r1 == 0) goto L4a
                    com.bytedance.android.live.base.model.user.IBaseUser r0 = r3.getOwner()
                    if (r0 == 0) goto L48
                    com.bytedance.android.live.api.IImageModel r0 = r0.getAvatarMedium()
                L41:
                    boolean r0 = r1.equalsOnlyUri(r0)
                    if (r0 != 0) goto L4a
                L47:
                    return r2
                L48:
                    r0 = r2
                    goto L41
                L4a:
                    com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = r4.getEpisodeExtra()
                    if (r0 != 0) goto L47
                    com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = r3.getEpisodeExtra()
                    if (r0 == 0) goto L47
                    java.lang.String r0 = "33ffdc"
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1898507Oy.getChangePayload(int, int):java.lang.Object");
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        diffResultCalculateDiff.dispatchUpdatesTo(this);
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(newList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        String idString;
        String str;
        C1898407Ox holder = (C1898407Ox) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.getClass();
        DataCenter dataCenter = holder.a.getDataCenter();
        VSLinkedRoomNode vSLinkedRoomNode = holder.f;
        if (vSLinkedRoomNode != null) {
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("enter_from_merge", "vs_player_detail");
            pairArr[1] = TuplesKt.to("enter_method", "vs_relevant_live_panel");
            IBaseUser owner = vSLinkedRoomNode.getOwner();
            if (owner != null) {
                idString = owner.getIdString();
            } else {
                idString = null;
            }
            pairArr[2] = TuplesKt.to("anchor_id", idString);
            pairArr[3] = TuplesKt.to("room_id", String.valueOf(vSLinkedRoomNode.getRoomId()));
            pairArr[4] = TuplesKt.to("action_type", "click");
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (vSLinkedRoomNode.isVS()) {
                mapMutableMapOf.putAll(AnonymousClass0701.LJIIJJI().LIZJ(vSLinkedRoomNode));
            }
            if (dataCenter != null) {
                if (DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
                    str = "portrait";
                } else {
                    str = "landscape";
                }
                mapMutableMapOf.put("vs_screen_type", str);
                mapMutableMapOf.put("background_room_id", String.valueOf(C1883907Ji.LJ(dataCenter).getRoomId()));
            }
            Map<String, String> mapLIZ = C1883507Je.LIZ(dataCenter);
            if (mapLIZ != null) {
                mapMutableMapOf.putAll(mapLIZ);
            }
            AnonymousClass0701.LJIIJJI().sendLog("livesdk_live_show", mapMutableMapOf, C274780Aj3.class);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i3 = C1898407Ox.g;
        ITabView.Scene scene = this.b;
        Intrinsics.checkNotNullParameter(scene, "scene");
        int i4 = C1897707Oq.LIZ[scene.ordinal()];
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3 && i4 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = R.layout.__res_0x7f0d3edf;
            } else {
                i2 = R.layout.__res_0x7f0d3ede;
            }
        } else {
            i2 = R.layout.__res_0x7f0d3ee1;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1898407Ox(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(C1898407Ox holder, int i) {
        IImageModel avatarMedium;
        Intrinsics.checkNotNullParameter(holder, "holder");
        VSLinkedRoomNode roomNode = (VSLinkedRoomNode) ((ArrayList) this.d).get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(roomNode, "roomNode");
        holder.f = roomNode;
        HSImageView hSImageView = holder.b;
        IBaseUser owner = roomNode.getOwner();
        if (owner != null) {
            avatarMedium = owner.getAvatarMedium();
        } else {
            avatarMedium = null;
        }
        ImageLoader.LIZ(hSImageView, avatarMedium, UtilityKotlinExtentionsKt.LJIIJ(33), UtilityKotlinExtentionsKt.LJIIJ(33));
        holder.c.setText(roomNode.getTitle());
        TextView textView = holder.e;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(holder, 833));
        }
        SimpleDraweeView simpleDraweeView = holder.d;
        if (simpleDraweeView != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            Object objProvideService = VSScopeUtil.INSTANCE.provideService(InterfaceC1884507Jo.class);
            Intrinsics.checkNotNull(objProvideService);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(((InterfaceC1884507Jo) objProvideService).hb("/vs/ttlive_vs_linked_room_living.webp"));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.c, new ACListenerS40S0100000_2(holder, 834));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.b, new ACListenerS40S0100000_2(holder, 835));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS40S0100000_2(holder, 836));
        holder.itemView.setTag(holder);
    }

    public C1898307Ow(DataCenter dataCenter, ITabView.Scene scene, Function0<Unit> dismissAction) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        this.a = dataCenter;
        this.b = scene;
        this.c = dismissAction;
        this.d = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C1898407Ox holder = (C1898407Ox) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
        } else {
            if (!Intrinsics.areEqual(payloads.get(0), "33ffdc")) {
                return;
            }
            VSLinkedRoomNode roomNode = (VSLinkedRoomNode) ((ArrayList) this.d).get(i);
            holder.getClass();
            Intrinsics.checkNotNullParameter(roomNode, "roomNode");
            holder.f = roomNode;
        }
    }
}
