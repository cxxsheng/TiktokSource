package X;

import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.at.BaseAtModule2;
import com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0deY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062750deY extends BaseAtModule2 {
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f2879O;

    @Override // X.InterfaceC1062950des
    public final List<DmtTextView> LJIILIIL() {
        LJJLIIIIJ();
        return CollectionsKt__CollectionsJVMKt.listOf(this.n);
    }

    @Override // X.InterfaceC1062950des
    public final List<RecyclerView> LJIJJLI() {
        LJJLIIIIJ();
        return CollectionsKt__CollectionsJVMKt.listOf(this.f12700m);
    }

    @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2
    public final void dismiss() {
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2
    public final void LJJIJ() {
        C1062840deh c1062840deh = new C1062840deh(this.e.d, 2);
        this.B = c1062840deh;
        String str = this.u;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1062840deh.F = str;
    }

    @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2
    public final void LJJIJIIJIL() {
        if (this.L != null) {
            LJJJJZI();
            return;
        }
        super.LJJIJIIJIL();
        C1062840deh c1062840deh = this.B;
        if (c1062840deh != null) {
            c1062840deh.B = new C05FK() { // from class: X.0dec
                @Override // X.C05FK
                public final void LIZ(int i, C1062920dep summonFriendItem) {
                    Editable text;
                    int selectionStart;
                    boolean zLIZ;
                    SummonFriendList summonFriendListLJIIIIZZ;
                    LogPbBean logPbBean;
                    String imprId;
                    String strLJIILL;
                    String strLJIILL2;
                    String str;
                    ArrayList<TextExtraStruct> textExtraStructList;
                    C1062840deh c1062840deh2;
                    String strLJIILL3;
                    Set<String> setLIZIZ;
                    String strLJIILL4;
                    Intrinsics.checkNotNullParameter(summonFriendItem, "summonFriendItem");
                    C1062750deY c1062750deY = this.LIZ;
                    CommentAtSearchLayout commentAtSearchLayout = c1062750deY.q;
                    int length = 0;
                    if (commentAtSearchLayout != null && commentAtSearchLayout.c) {
                        return;
                    }
                    C1062840deh c1062840deh3 = c1062750deY.B;
                    if (c1062840deh3 != null && c1062840deh3.E == 1) {
                        c1062750deY.f2879O = true;
                        c1062750deY.ue0();
                    }
                    CommentMentionEditText commentMentionEditTextLJJIZ = c1062750deY.LJJIZ();
                    String strLJIIL = null;
                    if (commentMentionEditTextLJJIZ != null) {
                        text = commentMentionEditTextLJJIZ.getText();
                    } else {
                        text = null;
                    }
                    CommentMentionEditText commentMentionEditTextLJJIZ2 = c1062750deY.LJJIZ();
                    if (commentMentionEditTextLJJIZ2 != null) {
                        selectionStart = commentMentionEditTextLJJIZ2.getSelectionStart();
                    } else {
                        selectionStart = 0;
                    }
                    String strLJJJJI = c1062750deY.LJJJJI(false);
                    String str2 = "";
                    if (strLJJJJI == null) {
                        strLJJJJI = "";
                    }
                    if (text != null) {
                        text.delete(selectionStart - strLJJJJI.length(), selectionStart);
                    }
                    User userLIZIZ = C1918420zuf.LIZIZ(summonFriendItem.LIZ());
                    if (userLIZIZ == null) {
                        return;
                    }
                    if (!summonFriendItem.LJ || ((c1062840deh2 = c1062750deY.B) != null && c1062840deh2.E == 1)) {
                        String nickname = userLIZIZ.getNickname();
                        int followStatus = userLIZIZ.getFollowStatus();
                        CommentMentionEditText commentMentionEditTextLJJIZ3 = c1062750deY.LJJIZ();
                        if (commentMentionEditTextLJJIZ3 != null && (textExtraStructList = commentMentionEditTextLJJIZ3.getTextExtraStructList()) != null && textExtraStructList.size() >= 5) {
                            DmtToast.makeNeutralToast(c1062750deY.LJJ(), R.string.__res_0x7f1156d0).show();
                            return;
                        }
                        c1062750deY.v = true;
                        CommentMentionEditText commentMentionEditTextLJJIZ4 = c1062750deY.LJJIZ();
                        if (commentMentionEditTextLJJIZ4 != null) {
                            String strLIZIZ = C10W6.LIZIZ(userLIZIZ);
                            C1918430zug c1918430zugLIZ = summonFriendItem.LIZ();
                            if (c1918430zugLIZ != null) {
                                strLJIILL2 = c1918430zugLIZ.LJIILL();
                            } else {
                                strLJIILL2 = null;
                            }
                            C1918430zug c1918430zugLIZ2 = summonFriendItem.LIZ();
                            if (c1918430zugLIZ2 != null) {
                                strLJIIL = c1918430zugLIZ2.LJIIL();
                            }
                            C1062840deh c1062840deh4 = c1062750deY.B;
                            if (c1062840deh4 == null || (str = c1062840deh4.F) == null) {
                                str = "";
                            }
                            zLIZ = C1065430dis.LIZ(commentMentionEditTextLJJIZ4, new C1065440dit(followStatus, strLIZIZ, strLJIILL2, strLJIIL, str));
                        } else {
                            zLIZ = false;
                        }
                        c1062750deY.v = false;
                        if (zLIZ) {
                            InterfaceC1062900den interfaceC1062900den = c1062750deY.L;
                            if (interfaceC1062900den != null) {
                                C1918430zug c1918430zugLIZ3 = summonFriendItem.LIZ();
                                if (c1918430zugLIZ3 == null || (strLJIILL = c1918430zugLIZ3.LJIILL()) == null) {
                                    strLJIILL = "";
                                }
                                interfaceC1062900den.LJIIJJI(strLJIILL, true);
                            }
                            InterfaceC1062900den interfaceC1062900den2 = c1062750deY.L;
                            if (interfaceC1062900den2 != null && (summonFriendListLJIIIIZZ = interfaceC1062900den2.LJIIIIZZ()) != null && (logPbBean = summonFriendListLJIIIIZZ.getLogPbBean()) != null && (imprId = logPbBean.getImprId()) != null) {
                                str2 = imprId;
                            }
                            C1062810dee.LJI(str2);
                            InterfaceC1055700dTB interfaceC1055700dTB = c1062750deY.e.E;
                            if (interfaceC1055700dTB != null) {
                                int length2 = strLJJJJI.length();
                                if (nickname != null) {
                                    length = nickname.length();
                                }
                                int i2 = i + 1;
                                interfaceC1055700dTB.LJI(new C1055020dS5("board_head", length2, length, i2, strLJJJJI, userLIZIZ, i2));
                            }
                            InterfaceC1055700dTB interfaceC1055700dTB2 = c1062750deY.e.E;
                            if (interfaceC1055700dTB2 == null) {
                                return;
                            }
                            interfaceC1055700dTB2.LJ();
                            return;
                        }
                        DmtToast.makeNeutralToast(c1062750deY.LJJ(), R.string.__res_0x7f1105c2).show();
                        return;
                    }
                    c1062750deY.w = true;
                    InterfaceC1062900den interfaceC1062900den3 = c1062750deY.L;
                    if (interfaceC1062900den3 != null) {
                        C1918430zug c1918430zugLIZ4 = summonFriendItem.LIZ();
                        if (c1918430zugLIZ4 == null || (strLJIILL4 = c1918430zugLIZ4.LJIILL()) == null) {
                            strLJIILL4 = "";
                        }
                        interfaceC1062900den3.LJIIJJI(strLJIILL4, false);
                    }
                    InterfaceC1062900den interfaceC1062900den4 = c1062750deY.L;
                    if (interfaceC1062900den4 == null || (setLIZIZ = interfaceC1062900den4.LIZIZ()) == null || setLIZIZ.isEmpty()) {
                        c1062750deY.ue0();
                    }
                    CommentMentionEditText commentMentionEditTextLJJIZ5 = c1062750deY.LJJIZ();
                    if (commentMentionEditTextLJJIZ5 != null) {
                        C1918430zug c1918430zugLIZ5 = summonFriendItem.LIZ();
                        if (c1918430zugLIZ5 != null && (strLJIILL3 = c1918430zugLIZ5.LJIILL()) != null) {
                            str2 = strLJIILL3;
                        }
                        commentMentionEditTextLJJIZ5.LJFF(str2);
                    }
                    c1062750deY.w = false;
                }
            };
        }
    }

    public final void LJJLIIIIJ() {
        RecyclerView recyclerView;
        DmtTextView dmtTextView;
        if (this.N) {
            return;
        }
        this.N = true;
        View view = this.d;
        ViewGroup viewGroup = null;
        if (view != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wpy);
        } else {
            recyclerView = null;
        }
        this.f12700m = recyclerView;
        View view2 = this.d;
        if (view2 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._197_res_0x7f0ab76e);
        } else {
            dmtTextView = null;
        }
        this.n = dmtTextView;
        View view3 = this.d;
        if (view3 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.w35);
        }
        this.p = viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2
    public final void LJJJLL(boolean z) {
        super.LJJJLL(true);
        if (this.f2879O) {
            this.f2879O = false;
            return;
        }
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        DmtTextView dmtTextView = this.n;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1062750deY(C1055690dTA inputContext, C1062710deU viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }
}
