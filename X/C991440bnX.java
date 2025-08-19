package X;

import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.LiveViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.LynxViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.TempoViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.VideoViewModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bnX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991440bnX {
    public final C991430bnW LIZ;
    public final C991540bnh LIZIZ;

    public C991440bnX(C991430bnW guessLikeContext) {
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        this.LIZ = guessLikeContext;
        this.LIZIZ = new C991540bnh(guessLikeContext);
    }

    public final C992170boi LIZIZ(final GuessLikeNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        String strLJ = node.LJ();
        if (strLJ == null) {
            return null;
        }
        switch (strLJ.hashCode()) {
            case -1735026955:
                if (!strLJ.equals("feed_tempo_card")) {
                    return null;
                }
                return new TempoViewModel(this.LIZ, node);
            case -1005056856:
                if (!strLJ.equals("feed_mock_image_card")) {
                    return null;
                }
                final C991430bnW c991430bnW = this.LIZ;
                return new C992170boi(c991430bnW, node) { // from class: X.0bne
                    @Override // X.C992170boi
                    public final int LJJIIJ() {
                        return 5;
                    }

                    @Override // X.C992170boi
                    public final boolean LJJIIJZLJL() {
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c991430bnW, node);
                        Intrinsics.checkNotNullParameter(c991430bnW, "context");
                        Intrinsics.checkNotNullParameter(node, "node");
                    }
                };
            case -445966955:
                if (!strLJ.equals("feed_video_card")) {
                    return null;
                }
                return new VideoViewModel(this.LIZ, node);
            case 623259863:
                if (!strLJ.equals("feed_lynx_card")) {
                    return null;
                }
                return new LynxViewModel(this.LIZ, node);
            case 769206562:
                if (!strLJ.equals("feed_live_card")) {
                    return null;
                }
                return new LiveViewModel(this.LIZ, node);
            default:
                return null;
        }
    }

    public final C992170boi LIZ(String subType) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        int iHashCode = subType.hashCode();
        if (iHashCode != -575742105) {
            if (iHashCode != 230078346) {
                if (iHashCode == 2046881505 && subType.equals("feed_skeleton_card")) {
                    final C991430bnW c991430bnW = this.LIZ;
                    final GuessLikeNode guessLikeNode = new GuessLikeNode(null, null, "refresh", null, null, null, null, null, null);
                    guessLikeNode.LJIILIIL(new C1910490zhs(null, null, null, CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(2.5f), Float.valueOf(5.0f), Float.valueOf(0.0f)}), null, null, null, null, null, null, false, null, null));
                    guessLikeNode.LJIILLIIL();
                    guessLikeNode.LJIILL("feed_skeleton_card");
                    return new C992170boi(c991430bnW, guessLikeNode) { // from class: X.0bng
                        @Override // X.C992170boi
                        public final int LJJIIJ() {
                            return 3;
                        }

                        @Override // X.C992170boi
                        public final boolean LJJIIJZLJL() {
                            return false;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(c991430bnW, guessLikeNode);
                            Intrinsics.checkNotNullParameter(c991430bnW, "context");
                            Intrinsics.checkNotNullParameter(guessLikeNode, "node");
                        }
                    };
                }
            } else if (subType.equals("feed_net_error_card")) {
                final C991430bnW c991430bnW2 = this.LIZ;
                final GuessLikeNode guessLikeNode2 = new GuessLikeNode(null, null, "refresh", null, null, null, null, null, null);
                guessLikeNode2.LJIILLIIL();
                guessLikeNode2.LJIILL("feed_net_error_card");
                return new C992170boi(c991430bnW2, guessLikeNode2) { // from class: X.0bnf
                    @Override // X.C992170boi
                    public final int LJJIIJ() {
                        return -1;
                    }

                    @Override // X.C992170boi
                    public final boolean LJJIIJZLJL() {
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c991430bnW2, guessLikeNode2);
                        Intrinsics.checkNotNullParameter(c991430bnW2, "context");
                        Intrinsics.checkNotNullParameter(guessLikeNode2, "node");
                    }
                };
            }
        } else if (subType.equals("feed_login_card")) {
            final C991430bnW c991430bnW3 = this.LIZ;
            final GuessLikeNode guessLikeNode3 = new GuessLikeNode(null, null, "refresh", null, null, null, null, null, null);
            guessLikeNode3.LJIILLIIL();
            guessLikeNode3.LJIILL("feed_login_card");
            return new C992170boi(c991430bnW3, guessLikeNode3) { // from class: X.0bnd
                @Override // X.C992170boi
                public final int LJJIIJ() {
                    return 4;
                }

                @Override // X.C992170boi
                public final boolean LJJIIJZLJL() {
                    return false;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c991430bnW3, guessLikeNode3);
                    Intrinsics.checkNotNullParameter(c991430bnW3, "context");
                    Intrinsics.checkNotNullParameter(guessLikeNode3, "node");
                }
            };
        }
        final C991430bnW c991430bnW4 = this.LIZ;
        final GuessLikeNode guessLikeNode4 = new GuessLikeNode(null, null, "refresh", null, null, null, null, null, null);
        return new C992170boi(c991430bnW4, guessLikeNode4) { // from class: X.0bnc
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c991430bnW4, guessLikeNode4);
                Intrinsics.checkNotNullParameter(c991430bnW4, "context");
                Intrinsics.checkNotNullParameter(guessLikeNode4, "node");
            }
        };
    }
}
