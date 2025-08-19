package X;

import Y.AObjectS151S0100000_13;
import com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow;
import com.ss.android.ugc.aweme.c2feed.helper.AbsVideoCoverShrinkUtil;
import com.ss.android.ugc.aweme.c2feed.helper.FixSizeLinkedList;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M1a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565830M1a extends C2RecommendAbsFlow {
    public Boolean Q;

    public C565830M1a() {
        this(null, 7);
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow
    public final int dm1() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow
    public final void em1() {
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow, com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final String getEventType() {
        return C2Scene.HOMEPAGE_HUBBLE.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow, com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) {
        Object obj;
        super.ml1(map);
        Boolean bool = null;
        if (map != null) {
            obj = map.get("is_tidy");
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        }
        this.Q = bool;
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow
    public final C1BH6 am1(HashMap<String, Object> map) {
        String jSONString;
        C1BH6 c1bh6Am1 = super.am1(map);
        c1bh6Am1.D = Integer.valueOf(this.D);
        c1bh6Am1.E = Integer.valueOf(((ArrayList) nl1()).size());
        C0MDE.LIZ.getClass();
        FixSizeLinkedList<String> fixSizeLinkedList = C0MDE.LIZJ;
        String strJoinToString$default = null;
        if (fixSizeLinkedList.size() == 0) {
            jSONString = null;
        } else {
            jSONString = FormatExtensionKtKt.toJSONString(fixSizeLinkedList);
        }
        c1bh6Am1.v = jSONString;
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String eventType = getEventType();
        c2VariableStore.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        c1bh6Am1.w = C2VariableStore.LJIIIZ(eventType).LIZIZ;
        FixSizeLinkedList<String> fixSizeLinkedList2 = C0MDE.LJ;
        if (fixSizeLinkedList2.size() != 0) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toSet(fixSizeLinkedList2), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        c1bh6Am1.y = strJoinToString$default;
        c1bh6Am1.x = Boolean.FALSE;
        c1bh6Am1.z = C2VariableStore.LJIILL(getEventType());
        c1bh6Am1.A = AbsVideoCoverShrinkUtil.LIZ(C565840M1b.LIZJ);
        c1bh6Am1.LIZIZ(map);
        return c1bh6Am1;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void yl1(List<Aweme> list, boolean z) {
        super.yl1(list, z);
    }

    public C565830M1a(C1B9D c1b9d, int i) {
        C554320Lhr config;
        c1b9d = (i & 1) != 0 ? null : c1b9d;
        if ((i & 2) != 0) {
            config = new C554320Lhr(true, true, false, false, 16);
        } else {
            config = null;
        }
        C555760LkB c2Config = (i & 4) != 0 ? new C555760LkB(null, null, null, false, false, 31) : null;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(c2Config, "c2Config");
        super(c1b9d, config, c2Config);
        this.Q = Boolean.FALSE;
        BaseDataFlowViewModel.this.l.observeForever(new AObjectS151S0100000_13(this, 49), false);
        BaseDataFlowViewModel.this.j.observeForever(new C509590Jru(new ALambdaS897S0100000_13(this, 186)), false);
    }
}
