package X;

import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType;
import com.ss.ugc.aweme.AnchorAnimation;
import com.ss.ugc.aweme.AnchorTextInfo;
import kotlin.Deprecated;

/* renamed from: X.19Ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21562519Ka extends InterfaceC861103Hy {
    @Deprecated(message = "移动至setAnimationOnStrategyManualControl,不需要构造AnchorAnimation对象")
    AnchorAnimation E();

    @Deprecated(message = "移动至startAnimationOnStrategyManualControl")
    void L(AnchorAnimationType anchorAnimationType);

    void LJLIIL(AnchorTextInfo anchorTextInfo, boolean z);

    @Deprecated(message = "迁移至resetAnchorAnimation")
    void LLIIIL();

    AnchorTextInfo LLL();

    C1033390ctC LLLIIII();

    void LLLLZLLLI(AnchorTextInfo anchorTextInfo);

    C1007470cDO e();

    AnchorTextInfo getSuffix();

    @Deprecated(message = "移动至setAnimationOnStrategyManualControl")
    void k(AnchorAnimation anchorAnimation);
}
