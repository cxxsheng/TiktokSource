package X;

import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.sticker.generic.mob.GenericEffectPanelInfoData;
import com.ss.android.ugc.aweme.sticker.generic.mob.IGenericEffectViewMob;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.util.AutoUseGenericEffectMatcher;
import com.ss.android.ugc.aweme.sticker.generic.util.AutoUseGenericEffectMatcherController;
import com.ss.android.ugc.aweme.sticker.generic.view.GenericEffectViewImpl;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Optional;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericEffectCategoryViewProvider;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView;
import com.ss.android.ugc.aweme.sticker.view.internal.main.DefaultTabBarProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1826180xVt implements InterfaceC1826220xVx {
    public final C1826370xWC LIZ;
    public final IGenericEffectDataManager LIZIZ;
    public final IGenericEffectViewMob LIZJ;
    public final GenericEffectPanelActions LIZLLL;
    public final GenericEffectPanelInfoData LJ;
    public final Function1<GenericEffectCategoryModel, Boolean> LJFF;
    public final List<AutoUseGenericEffectMatcher> LJI;
    public IGenericEffectCategoryViewProvider<C1369710lde, Fragment> LJII;

    @Override // X.InterfaceC1826220xVx
    public IGenericPanelView LIZ(AppCompatActivity activity, FrameLayout rootContainer, LifecycleOwner lifecycleOwner, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        GenericEffectDependency$Required genericEffectDependency$Required = new GenericEffectDependency$Required(this.LIZIZ, this.LIZLLL, this.LIZJ, this.LIZ.LJIIL);
        IGenericEffectViewMob iGenericEffectViewMob = this.LIZJ;
        GenericEffectPanelInfoData genericEffectPanelInfoData = this.LJ;
        C1826370xWC c1826370xWC = this.LIZ;
        GenericEffectViewImpl genericEffectViewImpl = new GenericEffectViewImpl(activity, rootContainer, lifecycleOwner, genericEffectDependency$Required, new GenericEffectDependency$Optional(iGenericEffectViewMob, genericEffectPanelInfoData, c1826370xWC.LJIIJJI.LJJIFFI, this.LJFF, 604), c1826370xWC, fragmentManager, null, this.LJII, new DefaultTabBarProvider(), true);
        Iterator it = ((ArrayList) this.LJI).iterator();
        while (it.hasNext()) {
            AutoUseGenericEffectMatcher autoUseGenericEffectMatcher = (AutoUseGenericEffectMatcher) it.next();
            AutoUseGenericEffectMatcherController autoUseGenericEffectMatcherController = genericEffectViewImpl.getAutoUseGenericEffectMatcherController();
            if (autoUseGenericEffectMatcherController != null) {
                autoUseGenericEffectMatcherController.addMatcher(autoUseGenericEffectMatcher);
            }
        }
        return genericEffectViewImpl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1826180xVt(C1826370xWC stickerViewConfigure, IGenericEffectDataManager genericEffectDataManager, IGenericEffectViewMob genericPanelMob, GenericEffectPanelActions uiAction, GenericEffectPanelInfoData genericEffectPanelInfoData, Function1<? super GenericEffectCategoryModel, Boolean> function1) {
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        Intrinsics.checkNotNullParameter(genericEffectDataManager, "genericEffectDataManager");
        Intrinsics.checkNotNullParameter(genericPanelMob, "genericPanelMob");
        Intrinsics.checkNotNullParameter(uiAction, "uiAction");
        this.LIZ = stickerViewConfigure;
        this.LIZIZ = genericEffectDataManager;
        this.LIZJ = genericPanelMob;
        this.LIZLLL = uiAction;
        this.LJ = genericEffectPanelInfoData;
        this.LJFF = function1;
        this.LJI = new ArrayList();
    }
}
