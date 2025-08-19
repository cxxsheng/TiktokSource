package Y;

import X.C0QWP;
import X.C0QYY;
import X.C0QZD;
import X.C0R2T;
import X.C0R2U;
import X.C0R3T;
import X.C0RWC;
import X.C0RWD;
import X.C10LK;
import X.C166Y;
import X.C2268221DjV;
import X.InterfaceC675470QUs;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsAwemeSearchKeywordFragment;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.AbsPreviewViewHolder;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.preview.DraftPreviewScene;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.widgets.DraftReShootBarView;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniStickerPanelScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ASListenerS9S0100000_16 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 5:
            case 7:
            case 8:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
            case 9:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 3:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 4:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 5:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 6:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 7:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 8:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case 10:
                onScrolled$8(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS9S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$2(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1) {
            C10LK.LJFF(((FlsAwemeSearchKeywordFragment) aSListenerS9S0100000_16.l0).getContext(), ((FlsAwemeSearchKeywordFragment) aSListenerS9S0100000_16.l0).f);
        }
    }

    public static final void onScrollStateChanged$6(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            ((C0QWP) aSListenerS9S0100000_16.l0).LIZLLL();
        }
    }

    public static final void onScrollStateChanged$7(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            C0RWC c0rwc = (C0RWC) aSListenerS9S0100000_16.l0;
            if (c0rwc.LJIIIIZZ) {
                c0rwc.LJIIIIZZ = false;
                return;
            }
            return;
        }
        if (1 != i) {
            return;
        }
        ((C0RWC) aSListenerS9S0100000_16.l0).LJIIIIZZ = true;
    }

    public static final void onScrollStateChanged$0(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 1 && i != 2) {
            return;
        }
        AppCompatEditText editText = ((AlbumSearchScene) aSListenerS9S0100000_16.l0).LLJLIL().getDuxInputView().getEditText();
        IBinder windowToken = ((AlbumSearchScene) aSListenerS9S0100000_16.l0).LLJLIL().getDuxInputView().getEditText().getWindowToken();
        Intrinsics.checkNotNullExpressionValue(windowToken, "getWindowToken(...)");
        AlbumSearchScene.LLLILZJ(editText, windowToken);
    }

    public static final void onScrollStateChanged$1(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (((C0QYY) aSListenerS9S0100000_16.l0).isEnabled()) {
            if (i != 0) {
                if (i == 1) {
                    if (((C0QYY) aSListenerS9S0100000_16.l0).getHandler() != null) {
                        QmiHandler.removeCallbacks2(((C0QYY) aSListenerS9S0100000_16.l0).getHandler(), ((C0QYY) aSListenerS9S0100000_16.l0).r);
                    }
                    C0QYY c0qyy = (C0QYY) aSListenerS9S0100000_16.l0;
                    c0qyy.n = true;
                    InterfaceC675470QUs interfaceC675470QUs = c0qyy.l;
                    if (interfaceC675470QUs != null) {
                        interfaceC675470QUs.LIZ();
                        return;
                    }
                    return;
                }
                return;
            }
            ((C0QYY) aSListenerS9S0100000_16.l0).d = recyclerView.computeVerticalScrollOffset();
            if (((C0QYY) aSListenerS9S0100000_16.l0).e.isSelected()) {
                return;
            }
            if (((C0QYY) aSListenerS9S0100000_16.l0).getHandler() != null) {
                ((C0QYY) aSListenerS9S0100000_16.l0).getHandler().postDelayed(((C0QYY) aSListenerS9S0100000_16.l0).r, 1000L);
            }
            InterfaceC675470QUs interfaceC675470QUs2 = ((C0QYY) aSListenerS9S0100000_16.l0).l;
            if (interfaceC675470QUs2 == null) {
                return;
            }
            interfaceC675470QUs2.LJ(recyclerView, false);
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (((C0QZD) aSListenerS9S0100000_16.l0).isEnabled()) {
            if (i != 0) {
                if (i == 1) {
                    if (((C0QZD) aSListenerS9S0100000_16.l0).getHandler() != null) {
                        QmiHandler.removeCallbacks2(((C0QZD) aSListenerS9S0100000_16.l0).getHandler(), ((C0QZD) aSListenerS9S0100000_16.l0).r);
                    }
                    ((C0QZD) aSListenerS9S0100000_16.l0).f2032m = true;
                    return;
                }
                return;
            }
            ((C0QZD) aSListenerS9S0100000_16.l0).d = recyclerView.computeVerticalScrollOffset();
            if (((C0QZD) aSListenerS9S0100000_16.l0).e.isSelected()) {
                return;
            }
            if (((C0QZD) aSListenerS9S0100000_16.l0).getHandler() != null) {
                ((C0QZD) aSListenerS9S0100000_16.l0).getHandler().postDelayed(((C0QZD) aSListenerS9S0100000_16.l0).r, 1000L);
            }
            ((C0QZD) aSListenerS9S0100000_16.l0).getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrollStateChanged$4(Y.ASListenerS9S0100000_16 r7, androidx.recyclerview.widget.RecyclerView r8, int r9) {
        /*
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            super.onScrollStateChanged(r8, r9)
            if (r9 != 0) goto L70
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r8.getLayoutManager()
            boolean r0 = r1 instanceof androidx.recyclerview.widget.GridLayoutManager
            r6 = 0
            if (r0 == 0) goto L75
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
        L15:
            r4 = 0
            if (r1 == 0) goto L73
            int r5 = r1.findFirstCompletelyVisibleItemPosition()
        L1c:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r8.getLayoutManager()
            boolean r0 = r1 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r0 == 0) goto L2c
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            if (r1 == 0) goto L2c
            int r4 = r1.findLastCompletelyVisibleItemPosition()
        L2c:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r3 = r8.findViewHolderForAdapterPosition(r5)
            if (r3 == 0) goto L71
            android.view.View r0 = r3.itemView
            if (r0 == 0) goto L71
            int r0 = r0.getTop()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L71
            int r0 = r0.intValue()
            float r2 = (float) r0
            java.lang.Object r0 = r7.l0
            X.166Y r0 = (X.C166Y) r0
            android.content.Context r1 = r0.getContext()
            r0 = 1128792064(0x43480000, float:200.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L61
            if (r5 == 0) goto L61
            int r0 = r5 + 1
            if (r0 > r4) goto L71
            androidx.recyclerview.widget.RecyclerView$ViewHolder r3 = r8.findViewHolderForAdapterPosition(r0)
        L61:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.poi.photopage.view.PoiVideoViewHolder
            if (r0 == 0) goto L70
            com.ss.android.ugc.aweme.poi.photopage.view.PoiVideoViewHolder r3 = (com.ss.android.ugc.aweme.poi.photopage.view.PoiVideoViewHolder) r3
            if (r3 == 0) goto L70
            java.lang.Object r0 = r7.l0
            X.166Y r0 = (X.C166Y) r0
            r0.vV(r3)
        L70:
            return
        L71:
            r3 = r6
            goto L61
        L73:
            r5 = 0
            goto L1c
        L75:
            r1 = r6
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS9S0100000_16.onScrollStateChanged$4(Y.ASListenerS9S0100000_16, androidx.recyclerview.widget.RecyclerView, int):void");
    }

    public static final void onScrollStateChanged$5(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i) {
        DraftReShootBarView draftReShootBarView;
        AwemeDraft awemeDraft;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i == 1) {
                C2268221DjV.LIZ().LJIIZILJ().LJJIL(((DraftPreviewScene) aSListenerS9S0100000_16.l0).k);
                return;
            }
            return;
        }
        ((DraftPreviewScene) aSListenerS9S0100000_16.l0).j = 0.0f;
        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(linearLayoutManager);
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(linearLayoutManager2);
            if (iFindFirstVisibleItemPosition != linearLayoutManager2.findLastVisibleItemPosition()) {
                return;
            }
            DraftPreviewScene draftPreviewScene = (DraftPreviewScene) aSListenerS9S0100000_16.l0;
            draftPreviewScene.a = iFindFirstVisibleItemPosition;
            if (iFindFirstVisibleItemPosition < 0) {
                return;
            }
            C0R3T c0r3t = draftPreviewScene.f;
            if (c0r3t != null && c0r3t.LLLLJI(iFindFirstVisibleItemPosition)) {
                VideoPublishEditModel videoPublishEditModelLLLLIL = c0r3t.LLLLIL(iFindFirstVisibleItemPosition);
                ArrayList<AwemeDraft> arrayList = c0r3t.c;
                if (arrayList != null && (awemeDraft = arrayList.get(iFindFirstVisibleItemPosition)) != null) {
                    c0r3t.a.Yk1(awemeDraft);
                }
                if (videoPublishEditModelLLLLIL != null) {
                    c0r3t.a.Zk1(videoPublishEditModelLLLLIL);
                }
            }
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(((DraftPreviewScene) aSListenerS9S0100000_16.l0).a);
            if (viewHolderFindViewHolderForAdapterPosition instanceof AbsPreviewViewHolder) {
                AbsPreviewViewHolder absPreviewViewHolder = (AbsPreviewViewHolder) viewHolderFindViewHolderForAdapterPosition;
                absPreviewViewHolder.f = true;
                absPreviewViewHolder.k2();
            }
            DraftReShootBarView draftReShootBarView2 = ((DraftPreviewScene) aSListenerS9S0100000_16.l0).g;
            Intrinsics.checkNotNull(draftReShootBarView2);
            if (draftReShootBarView2.getVisibility() == 0 && draftReShootBarView2.getAlpha() > 0.0f && (draftReShootBarView = ((DraftPreviewScene) aSListenerS9S0100000_16.l0).g) != null) {
                draftReShootBarView.setAlpha(1.0f);
            }
        }
        C2268221DjV.LIZ().LJIIZILJ().LJJI(((DraftPreviewScene) aSListenerS9S0100000_16.l0).k);
    }

    public static final void onScrolled$0(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$6(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            ((InfiniStickerPanelScene) aSListenerS9S0100000_16.l0).hideKeyboard();
        }
    }

    public static final void onScrolled$7(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            ((EditStickerPanelScene) aSListenerS9S0100000_16.l0).hideKeyboard();
        }
    }

    public static final void onScrolled$3(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C166Y c166y = (C166Y) aSListenerS9S0100000_16.l0;
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        float fDip2Px = UIUtils.dip2Px(c166y.getContext(), 100.0f);
        if (iComputeVerticalScrollOffset < fDip2Px) {
            int iArgb = Color.argb((int) ((((iComputeVerticalScrollOffset * 0.26d) / fDip2Px) + 0.34d) * 255), 0, 0, 0);
            int iArgb2 = Color.argb(0, 0, 0, 0);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
            gradientDrawable.setColors(new int[]{iArgb, iArgb2});
            View view = c166y.g;
            if (view != null) {
                view.setBackgroundColor(iArgb);
            }
            View view2 = c166y.h;
            if (view2 != null) {
                view2.setBackground(gradientDrawable);
            }
        }
        ((C166Y) aSListenerS9S0100000_16.l0).uV();
    }

    public static final void onScrolled$5(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        DraftPreviewScene draftPreviewScene = (DraftPreviewScene) aSListenerS9S0100000_16.l0;
        float f = draftPreviewScene.j + i2;
        draftPreviewScene.j = f;
        if (draftPreviewScene.i == 0.0f) {
            return;
        }
        float fAbs = Math.abs(f);
        DraftPreviewScene draftPreviewScene2 = (DraftPreviewScene) aSListenerS9S0100000_16.l0;
        float f2 = 5;
        if (fAbs > draftPreviewScene2.i / f2) {
            DraftReShootBarView draftReShootBarView = draftPreviewScene2.g;
            if (draftReShootBarView != null) {
                draftReShootBarView.setAlpha(0.0f);
                return;
            }
            return;
        }
        float fAbs2 = Math.abs(draftPreviewScene2.j);
        DraftPreviewScene draftPreviewScene3 = (DraftPreviewScene) aSListenerS9S0100000_16.l0;
        float f3 = 1 - (fAbs2 / (draftPreviewScene3.i / f2));
        DraftReShootBarView draftReShootBarView2 = draftPreviewScene3.g;
        if (draftReShootBarView2 != null) {
            draftReShootBarView2.setAlpha(f3);
        }
    }

    public static final void onScrolled$4(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int i3 = iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition;
        if (iFindLastVisibleItemPosition != 0 && i3 != 0) {
            C0R2T c0r2t = (C0R2T) aSListenerS9S0100000_16.l0;
            if (i3 > 0) {
                int i4 = c0r2t.LIZ;
                if (i4 == -1) {
                    c0r2t.LIZ = iFindFirstVisibleItemPosition;
                    c0r2t.LIZIZ = iFindLastVisibleItemPosition;
                    int i5 = iFindLastVisibleItemPosition + 1;
                    while (iFindFirstVisibleItemPosition < i5) {
                        C0R2U c0r2u = c0r2t.LIZJ;
                        if (c0r2u != null) {
                            Intrinsics.checkNotNull(c0r2u);
                            c0r2u.LIZIZ(iFindFirstVisibleItemPosition);
                        }
                        iFindFirstVisibleItemPosition++;
                    }
                    return;
                }
                if (iFindFirstVisibleItemPosition != i4) {
                    if (iFindFirstVisibleItemPosition <= i4) {
                        for (int i6 = iFindFirstVisibleItemPosition; i6 < i4; i6++) {
                            C0R2U c0r2u2 = c0r2t.LIZJ;
                            if (c0r2u2 != null) {
                                Intrinsics.checkNotNull(c0r2u2);
                                c0r2u2.LIZIZ(i6);
                            }
                        }
                    } else {
                        while (i4 < iFindFirstVisibleItemPosition) {
                            C0R2U c0r2u3 = c0r2t.LIZJ;
                            if (c0r2u3 != null) {
                                Intrinsics.checkNotNull(c0r2u3);
                                c0r2u3.LIZ();
                            }
                            i4++;
                        }
                    }
                    c0r2t.LIZ = iFindFirstVisibleItemPosition;
                }
                int i7 = c0r2t.LIZIZ;
                if (iFindLastVisibleItemPosition != i7) {
                    if (iFindLastVisibleItemPosition <= i7) {
                        for (int i8 = iFindLastVisibleItemPosition; i8 < i7; i8++) {
                            C0R2U c0r2u4 = c0r2t.LIZJ;
                            if (c0r2u4 != null) {
                                Intrinsics.checkNotNull(c0r2u4);
                                c0r2u4.LIZ();
                            }
                        }
                    } else {
                        while (i7 < iFindLastVisibleItemPosition) {
                            C0R2U c0r2u5 = c0r2t.LIZJ;
                            if (c0r2u5 != null) {
                                Intrinsics.checkNotNull(c0r2u5);
                                c0r2u5.LIZIZ(i7 + 1);
                            }
                            i7++;
                        }
                    }
                    c0r2t.LIZIZ = iFindLastVisibleItemPosition;
                    return;
                }
                return;
            }
            c0r2t.getClass();
        }
    }

    public static final void onScrolled$8(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i, int i2) {
        Effect effect;
        super.onScrolled(recyclerView, i, i2);
        C0RWC c0rwc = (C0RWC) aSListenerS9S0100000_16.l0;
        if (c0rwc.LJIIIZ || c0rwc.LJIIIIZZ) {
            int iFindLastVisibleItemPosition = c0rwc.LJ.findLastVisibleItemPosition();
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = c0rwc.LIZ.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
            if (viewHolderFindViewHolderForAdapterPosition != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewHolderFindViewHolderForAdapterPosition.itemView, iArr);
                int[] iArr2 = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c0rwc.LIZ, iArr2);
                int i3 = iArr[0];
                if (i3 != 0 && iArr2[0] != 0 && i3 + com.ss.android.ugc.tools.utils.UIUtils.dip2Px(10.0f) >= iArr2[0] + c0rwc.LIZ.getWidth()) {
                    iFindLastVisibleItemPosition--;
                }
            }
            for (int iFindFirstVisibleItemPosition = c0rwc.LJ.findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition; iFindFirstVisibleItemPosition++) {
                C0RWD c0rwd = c0rwc.LIZIZ;
                if (iFindFirstVisibleItemPosition >= 0) {
                    if (iFindFirstVisibleItemPosition < c0rwd.getItemCount()) {
                        effect = c0rwd.a.get(iFindFirstVisibleItemPosition);
                    }
                    if (c0rwd.b == null && effect != null) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("impr_position", c0rwd.c);
                        c0rwd.b.LIZJ(effect, null, "click_main_panel", iFindFirstVisibleItemPosition + 1, "main_panel", bundle);
                    }
                } else {
                    c0rwd.getClass();
                }
                effect = null;
                if (c0rwd.b == null) {
                }
            }
            ((C0RWC) aSListenerS9S0100000_16.l0).LJIIIZ = false;
        }
    }

    public static final void onScrolled$1(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i, int i2) {
        InterfaceC675470QUs interfaceC675470QUs = ((C0QYY) aSListenerS9S0100000_16.l0).l;
        if (interfaceC675470QUs != null) {
            interfaceC675470QUs.onScrolled(recyclerView, i, i2);
        }
        C0QYY c0qyy = (C0QYY) aSListenerS9S0100000_16.l0;
        if (c0qyy.o) {
            return;
        }
        if (!c0qyy.e.isSelected() && ((C0QYY) aSListenerS9S0100000_16.l0).isEnabled()) {
            C0QYY c0qyy2 = (C0QYY) aSListenerS9S0100000_16.l0;
            c0qyy2.setViewPositions(c0qyy2.LIZJ(recyclerView));
            C0QYY c0qyy3 = (C0QYY) aSListenerS9S0100000_16.l0;
            if (c0qyy3.p && c0qyy3.i != null && c0qyy3.getHandler() != null) {
                QmiHandler.removeCallbacks2(((C0QYY) aSListenerS9S0100000_16.l0).getHandler(), ((C0QYY) aSListenerS9S0100000_16.l0).r);
                ViewPropertyAnimator viewPropertyAnimator = ((C0QYY) aSListenerS9S0100000_16.l0).i;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                }
            }
            if (Math.abs(recyclerView.computeVerticalScrollOffset() - ((C0QYY) aSListenerS9S0100000_16.l0).d) > 8) {
                C0QYY c0qyy4 = (C0QYY) aSListenerS9S0100000_16.l0;
                if (c0qyy4.n) {
                    c0qyy4.n = false;
                    if (!C0QYY.LIZLLL(c0qyy4.h)) {
                        final C0QYY c0qyy5 = (C0QYY) aSListenerS9S0100000_16.l0;
                        c0qyy5.h.setAlpha(0.0f);
                        c0qyy5.h.setVisibility(0);
                        c0qyy5.h.setTranslationX(UIUtils.dip2Px(C2268221DjV.LIZIZ(), 20.0f));
                        c0qyy5.p = false;
                        c0qyy5.i = c0qyy5.h.animate().translationX(0.0f).alpha(1.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: X.0QYX
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                C0QYY c0qyy6 = c0qyy5;
                                c0qyy6.h.setTranslationX(0.0f);
                                c0qyy6.h.setAlpha(1.0f);
                            }
                        });
                        c0qyy5.LJFF();
                    }
                }
            }
        }
        if (((C0QYY) aSListenerS9S0100000_16.l0).f2030m != null && recyclerView.getLayoutManager() != null) {
            C0QYY c0qyy6 = (C0QYY) aSListenerS9S0100000_16.l0;
            String string = c0qyy6.f2030m.LJIIL(c0qyy6.LIZIZ(recyclerView.getLayoutManager())).toString();
            if (!((C0QYY) aSListenerS9S0100000_16.l0).q.equals(string)) {
                C0QYY c0qyy7 = (C0QYY) aSListenerS9S0100000_16.l0;
                c0qyy7.q = string;
                if (!C0QYY.LIZLLL(c0qyy7.g)) {
                    ((C0QYY) aSListenerS9S0100000_16.l0).LJFF();
                }
                ((C0QYY) aSListenerS9S0100000_16.l0).g.setText(string);
            }
        }
    }

    public static final void onScrolled$2(ASListenerS9S0100000_16 aSListenerS9S0100000_16, RecyclerView recyclerView, int i, int i2) {
        ((C0QZD) aSListenerS9S0100000_16.l0).getClass();
        C0QZD c0qzd = (C0QZD) aSListenerS9S0100000_16.l0;
        if (c0qzd.o) {
            return;
        }
        if (!c0qzd.e.isSelected() && ((C0QZD) aSListenerS9S0100000_16.l0).isEnabled()) {
            C0QZD c0qzd2 = (C0QZD) aSListenerS9S0100000_16.l0;
            c0qzd2.setViewPositions(c0qzd2.LIZIZ(recyclerView));
            C0QZD c0qzd3 = (C0QZD) aSListenerS9S0100000_16.l0;
            if (c0qzd3.p && c0qzd3.i != null && c0qzd3.getHandler() != null) {
                QmiHandler.removeCallbacks2(((C0QZD) aSListenerS9S0100000_16.l0).getHandler(), ((C0QZD) aSListenerS9S0100000_16.l0).r);
                ViewPropertyAnimator viewPropertyAnimator = ((C0QZD) aSListenerS9S0100000_16.l0).i;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                }
            }
            if (Math.abs(recyclerView.computeVerticalScrollOffset() - ((C0QZD) aSListenerS9S0100000_16.l0).d) > 8) {
                C0QZD c0qzd4 = (C0QZD) aSListenerS9S0100000_16.l0;
                if (c0qzd4.f2032m) {
                    c0qzd4.f2032m = false;
                    if (!C0QZD.LIZJ(c0qzd4.h)) {
                        final C0QZD c0qzd5 = (C0QZD) aSListenerS9S0100000_16.l0;
                        c0qzd5.h.setAlpha(0.0f);
                        c0qzd5.h.setVisibility(0);
                        c0qzd5.h.setTranslationX(UIUtils.dip2Px(c0qzd5.getContext(), 20.0f));
                        c0qzd5.p = false;
                        c0qzd5.i = c0qzd5.h.animate().translationX(0.0f).alpha(1.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: X.0QZI
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                C0QZD c0qzd6 = c0qzd5;
                                c0qzd6.h.setTranslationX(0.0f);
                                c0qzd6.h.setAlpha(1.0f);
                            }
                        });
                        c0qzd5.LJ();
                    }
                }
            }
        }
        if (((C0QZD) aSListenerS9S0100000_16.l0).l != null && recyclerView.getLayoutManager() != null) {
            C0QZD c0qzd6 = (C0QZD) aSListenerS9S0100000_16.l0;
            String string = c0qzd6.l.LJIIL(c0qzd6.LIZ(recyclerView.getLayoutManager())).toString();
            if (!((C0QZD) aSListenerS9S0100000_16.l0).q.equals(string)) {
                C0QZD c0qzd7 = (C0QZD) aSListenerS9S0100000_16.l0;
                c0qzd7.q = string;
                c0qzd7.g.setText(string);
                if (!C0QZD.LIZJ(((C0QZD) aSListenerS9S0100000_16.l0).g)) {
                    ((C0QZD) aSListenerS9S0100000_16.l0).LJ();
                }
            }
        }
    }
}
