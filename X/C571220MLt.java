package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571220MLt extends C577040MdP<StoryVideoContent> {
    @Override // X.C577040MdP, X.C0MXR
    public final Object LJ() {
        StoryVideoContent storyVideoContent = (StoryVideoContent) super.LJ();
        if (storyVideoContent != null) {
            storyVideoContent.setOnceView(true);
            return storyVideoContent;
        }
        return null;
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILIIL */
    public final BaseContent LJ() {
        StoryVideoContent storyVideoContent = (StoryVideoContent) super.LJ();
        if (storyVideoContent != null) {
            storyVideoContent.setOnceView(true);
            return storyVideoContent;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571220MLt(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        return ImOnceViewShowExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C571180MLp(injectionAware, this);
        }
        return LJFF(injectionAware);
    }
}
