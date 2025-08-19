package X;

import Y.ACListenerS4S0300000_2;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mL8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396670mL8 implements InterfaceC1396700mLB {
    public final ViewGroup LIZ;
    public final SmartImageView LIZIZ;
    public final DuxTextView LIZJ;
    public final View LIZLLL;
    public int LJ;
    public final /* synthetic */ C1396680mL9 LJFF;

    @Override // X.InterfaceC1396700mLB
    public final SmartImageView LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1396700mLB
    public final View LIZIZ() {
        return this.LIZ;
    }

    public C1396670mL8(C1396680mL9 c1396680mL9, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LJFF = c1396680mL9;
        this.LIZ = itemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m20);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_y_res_0x7f0ab807);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vag);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJ = 10;
    }

    @Override // X.InterfaceC1396700mLB
    public final void LIZJ(C1396690mLA folderInfoWrapper, int i) {
        String name;
        Intrinsics.checkNotNullParameter(folderInfoWrapper, "folderInfoWrapper");
        if (i != 0) {
            this.LIZLLL.setVisibility(0);
        }
        String name2 = null;
        if (this.LJFF.b == 0) {
            DuxTextView duxTextView = this.LIZJ;
            TextPaint paint = duxTextView.getPaint();
            FavoritesFolderInfo favoritesFolderInfo = folderInfoWrapper.LIZ;
            if (favoritesFolderInfo != null) {
                name = favoritesFolderInfo.getName();
            } else {
                name = null;
            }
            UtilsKt.LJIIIIZZ(duxTextView, (int) paint.measureText(name));
        }
        int i2 = folderInfoWrapper.LIZIZ;
        this.LJ = i2;
        switch (i2) {
            case 10:
                FavoritesFolderInfo favoritesFolderInfo2 = folderInfoWrapper.LIZ;
                if (favoritesFolderInfo2 != null && favoritesFolderInfo2.isFake()) {
                    this.LIZIZ.setImageDrawable(this.LJFF.LJII());
                    break;
                } else {
                    FavoritesFolderInfo favoritesFolderInfo3 = folderInfoWrapper.LIZ;
                    if (favoritesFolderInfo3 != null && favoritesFolderInfo3.isDefaultCover()) {
                        this.LIZIZ.setImageDrawable(BaseQuickCollectPopupWindow.LJFF(5.0f, 4.0f, -789516, -5197644, ContextCompat.getDrawable(this.LJFF.a.LIZ(), R.drawable.__res_0x7f082caa)));
                        break;
                    } else {
                        C1396680mL9 c1396680mL9 = this.LJFF;
                        c1396680mL9.LJIIIZ(folderInfoWrapper, c1396680mL9.a.LIZ(), this.LIZIZ, 4.0f);
                        break;
                    }
                }
                break;
            case 11:
                SmartImageView smartImageView = this.LIZIZ;
                C1396680mL9 c1396680mL92 = this.LJFF;
                Drawable drawable = ContextCompat.getDrawable(c1396680mL92.a.LIZ(), R.drawable.__res_0x7f082b44);
                c1396680mL92.getClass();
                smartImageView.setImageDrawable(BaseQuickCollectPopupWindow.LJFF(2.0f, 4.0f, 520093696, -1, drawable));
                break;
            case 12:
                SmartImageView smartImageView2 = this.LIZIZ;
                C1396680mL9 c1396680mL93 = this.LJFF;
                Drawable drawable2 = ContextCompat.getDrawable(c1396680mL93.a.LIZ(), R.drawable.__res_0x7f082e49);
                c1396680mL93.getClass();
                smartImageView2.setImageDrawable(BaseQuickCollectPopupWindow.LJFF(5.0f, 4.0f, 520093696, -1, drawable2));
                break;
        }
        DuxTextView duxTextView2 = this.LIZJ;
        FavoritesFolderInfo favoritesFolderInfo4 = folderInfoWrapper.LIZ;
        if (favoritesFolderInfo4 != null) {
            name2 = favoritesFolderInfo4.getName();
        }
        duxTextView2.setText(name2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS4S0300000_2(this.LJFF, this, folderInfoWrapper, 60));
    }
}
