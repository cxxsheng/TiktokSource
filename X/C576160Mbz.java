package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mbz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576160Mbz {
    public static final void LIZJ(InterfaceC576170Mc0 sireContext) {
        Intrinsics.checkNotNullParameter(sireContext, "sireContext");
        if (!sireContext.isWallpaperFinalSet()) {
            View viewProvideTextWallpaperMaskView = sireContext.provideTextWallpaperMaskView();
            if (viewProvideTextWallpaperMaskView != null) {
                viewProvideTextWallpaperMaskView.setBackgroundResource(0);
            }
            View viewProvideAllContentWallpaperMaskView = sireContext.provideAllContentWallpaperMaskView();
            if (viewProvideAllContentWallpaperMaskView != null) {
                C1707880uR5.LIZLLL(viewProvideAllContentWallpaperMaskView);
                return;
            }
            return;
        }
        View viewProvideTextWallpaperMaskView2 = sireContext.provideTextWallpaperMaskView();
        if (viewProvideTextWallpaperMaskView2 != null) {
            viewProvideTextWallpaperMaskView2.setBackgroundResource(R.drawable.im_bg_msg_card_wallpaper_mask);
        }
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZJ(viewProvideTextWallpaperMaskView2);
        View viewProvideAllContentWallpaperMaskView2 = sireContext.provideAllContentWallpaperMaskView();
        if (viewProvideAllContentWallpaperMaskView2 == null) {
            return;
        }
        C1707880uR5.LIZLLL(viewProvideAllContentWallpaperMaskView2);
    }

    public static final void LJFF(InterfaceC576170Mc0 sireContext) {
        Intrinsics.checkNotNullParameter(sireContext, "sireContext");
        if (!sireContext.isWallpaperFinalSet()) {
            View viewProvideTextWallpaperMaskView = sireContext.provideTextWallpaperMaskView();
            if (viewProvideTextWallpaperMaskView != null) {
                viewProvideTextWallpaperMaskView.setBackgroundResource(0);
            }
            View viewProvideAllContentWallpaperMaskView = sireContext.provideAllContentWallpaperMaskView();
            if (viewProvideAllContentWallpaperMaskView != null) {
                C1707880uR5.LIZLLL(viewProvideAllContentWallpaperMaskView);
                return;
            }
            return;
        }
        View viewProvideTextWallpaperMaskView2 = sireContext.provideTextWallpaperMaskView();
        if (viewProvideTextWallpaperMaskView2 != null) {
            viewProvideTextWallpaperMaskView2.setBackgroundResource(0);
        }
        View viewProvideAllContentWallpaperMaskView2 = sireContext.provideAllContentWallpaperMaskView();
        if (viewProvideAllContentWallpaperMaskView2 == null) {
            return;
        }
        C1707880uR5.LJFF(viewProvideAllContentWallpaperMaskView2);
    }

    public static final void LJ(InterfaceC576170Mc0 sireContext, int i) {
        Intrinsics.checkNotNullParameter(sireContext, "sireContext");
        View contentView = sireContext.getContentView();
        if (contentView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = contentView.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).gravity = i;
        } else {
            C576020Mbl.LIZ("contentView is not in LinearLayout! when updateContentViewGravity.");
        }
    }

    public static final void LIZIZ(InterfaceC576170Mc0 sireContext, C1702080uHj c1702080uHj) {
        Context context;
        Message currentMsg;
        Intrinsics.checkNotNullParameter(sireContext, "sireContext");
        View contentView = sireContext.getContentView();
        if (contentView == null || (context = contentView.getContext()) == null || (currentMsg = sireContext.getCurrentMsg()) == null) {
            return;
        }
        Drawable drawableProvideTextDyDrawableBgIfNeed = sireContext.provideTextDyDrawableBgIfNeed();
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(false);
        View contentAndSireContainer = sireContext.getContentAndSireContainer();
        if (contentAndSireContainer != null) {
            contentAndSireContainer.setBackgroundResource(0);
        }
        if (c1702080uHj != null) {
            c1702080uHj.LIZJ = null;
            if (c1702080uHj.LJJLIIIIJ && c1702080uHj.LIZLLL != null) {
                View viewProvideTextContentContainer = sireContext.provideTextContentContainer();
                if (viewProvideTextContentContainer != null) {
                    viewProvideTextContentContainer.setBackground(c1702080uHj.LIZLLL);
                    return;
                }
                return;
            }
        }
        boolean zIsMsgSender = sireContext.isMsgSender();
        Drawable drawableLIZ = LIZ(context, currentMsg, zIsMsgSender, sireContext.getHighLight(), drawableProvideTextDyDrawableBgIfNeed, c0mysLIZ);
        View viewProvideTextContentContainer2 = sireContext.provideTextContentContainer();
        if (viewProvideTextContentContainer2 != null) {
            viewProvideTextContentContainer2.setBackground(drawableLIZ);
        }
        if (!zIsMsgSender && c1702080uHj != null) {
            c1702080uHj.LIZLLL = drawableLIZ;
        }
    }

    public static final void LIZLLL(InterfaceC576170Mc0 sireContext, C1702080uHj c1702080uHj) {
        Context context;
        Message currentMsg;
        Intrinsics.checkNotNullParameter(sireContext, "sireContext");
        View contentView = sireContext.getContentView();
        if (contentView == null || (context = contentView.getContext()) == null || (currentMsg = sireContext.getCurrentMsg()) == null) {
            return;
        }
        Drawable drawableProvideTextDyDrawableBgIfNeed = sireContext.provideTextDyDrawableBgIfNeed();
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(false);
        View viewProvideTextContentContainer = sireContext.provideTextContentContainer();
        if (viewProvideTextContentContainer != null) {
            viewProvideTextContentContainer.setBackgroundResource(0);
        }
        if (c1702080uHj != null) {
            c1702080uHj.LIZLLL = null;
            if (c1702080uHj.LJJLIIIIJ && c1702080uHj.LIZJ != null) {
                View contentAndSireContainer = sireContext.getContentAndSireContainer();
                if (contentAndSireContainer != null) {
                    contentAndSireContainer.setBackground(c1702080uHj.LIZJ);
                    return;
                }
                return;
            }
        }
        boolean zIsMsgSender = sireContext.isMsgSender();
        Drawable drawableLIZ = LIZ(context, currentMsg, zIsMsgSender, sireContext.getHighLight(), drawableProvideTextDyDrawableBgIfNeed, c0mysLIZ);
        View contentAndSireContainer2 = sireContext.getContentAndSireContainer();
        if (contentAndSireContainer2 != null) {
            contentAndSireContainer2.setBackground(drawableLIZ);
        }
        if (!zIsMsgSender && c1702080uHj != null) {
            c1702080uHj.LIZJ = drawableLIZ;
        }
    }

    public static final Drawable LIZ(Context context, Message message, boolean z, boolean z2, Drawable drawable, C0MYS otherConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(otherConfig, "otherConfig");
        if (drawable == null) {
            return null;
        }
        if (!z) {
            if (C1709040uSx.LJIILL(message)) {
                return ContextCompat.getDrawable(context, otherConfig.LIZIZ);
            }
            if (z2) {
                return ContextCompat.getDrawable(context, otherConfig.LJJIIJ);
            }
            return ContextCompat.getDrawable(context, otherConfig.LIZ);
        }
        return drawable;
    }
}
