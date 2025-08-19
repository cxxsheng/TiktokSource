package X;

import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HIz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359821HIz extends C1HJ4<TopicDetailViewModel> implements InterfaceC2248008kd {
    @Override // X.InterfaceC2248008kd
    public final ChallengeDetailParam LIZ() {
        return ((TopicDetailViewModel) this.LIZ).Zk1().getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2359821HIz(TopicDetailViewModel vm) {
        super(vm);
        Intrinsics.checkNotNullParameter(vm, "vm");
    }
}
