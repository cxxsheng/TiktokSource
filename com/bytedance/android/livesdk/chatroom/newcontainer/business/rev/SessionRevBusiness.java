package com.bytedance.android.livesdk.chatroom.newcontainer.business.rev;

import X.C04Q7;
import X.C04QA;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import X.C272530AfQ;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.depend.rerank.IReRankWebcastRoomFragmentPanel;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes52.dex */
public final class SessionRevBusiness extends C04Q7<LiveContext> {
    public C1161304Zk c;
    public final IHostBusiness b = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
    public final C272530AfQ d = new IReRankWebcastRoomFragmentPanel() { // from class: X.0AfQ
        @Override // com.bytedance.android.livehostapi.business.depend.rerank.IReRankWebcastRoomFragmentPanel
        public final int getCurIndex() {
            C1161304Zk c1161304Zk = this.a.c;
            if (c1161304Zk != null) {
                return c1161304Zk.LJIILL;
            }
            return -1;
        }

        @Override // com.bytedance.android.livehostapi.business.depend.rerank.IReRankWebcastRoomFragmentPanel
        public final List<FeedItem> B2() {
            C1161304Zk c1161304Zk = this.a.c;
            if (c1161304Zk != null) {
                return ((InterfaceC272500AfN) c1161304Zk.LIZ(InterfaceC272500AfN.class)).B2();
            }
            return null;
        }

        @Override // com.bytedance.android.livehostapi.business.depend.rerank.IReRankWebcastRoomFragmentPanel
        public final String getEnterSource() {
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            String value = Mob.CC.getValue("enter_from_merge", filter);
            String value2 = Mob.CC.getValue("enter_method", filter);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(value);
            sb.append('-');
            sb.append(value2);
            return StringBuilderCache.release(sb);
        }

        @Override // com.bytedance.android.livehostapi.business.depend.rerank.IReRankWebcastRoomFragmentPanel
        public final JSONArray RM(long j) {
            return C461801kD.LIZ(j);
        }

        @Override // com.bytedance.android.livehostapi.business.depend.rerank.IReRankWebcastRoomFragmentPanel
        public final void replaceFeedItems(int i, List<? extends FeedItem> list, List<? extends FeedItem> list2, InterfaceC272720Afj callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            C1161304Zk c1161304Zk = this.a.c;
            if (c1161304Zk != null) {
                ((InterfaceC272500AfN) c1161304Zk.LIZ(InterfaceC272500AfN.class)).replaceFeedItems(i, list, list2, callback);
            }
        }
    };

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJII(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context;
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (containerLifecycle != null) {
            C04QA.LIZJ(containerLifecycle, new ALambdaS837S0100000_6(this, 194));
            C04QA.LJI(containerLifecycle, AFLambdaS302S0000000_6.get$arr$(229));
            C04QA.LJII(containerLifecycle, AFLambdaS302S0000000_6.get$arr$(230));
            C04QA.LIZLLL(containerLifecycle, new ALambdaS837S0100000_6(this, 195));
            return null;
        }
        return null;
    }
}
