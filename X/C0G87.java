package X;

import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.sticker.presenter.DefaultStickerDataManager;
import com.ss.android.ugc.aweme.sticker.repository.api.IGenericTemplateResourceDownloader;
import com.ss.android.ugc.aweme.sticker.template.IGenericTemplateRepository;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G87, reason: invalid class name */
/* loaded from: classes2.dex */
public class C0G87 implements C0G8A {
    public final AppCompatActivity LIZ;
    public final ObjectContainer LIZIZ;
    public final C0G77 LIZJ;
    public final InterfaceC1357870lKY LIZLLL;
    public final C0GDR LJ;
    public final List<EffectCategoryModel> LJFF;
    public final C701480RWt LJI;
    public C0RRS LJII;
    public InterfaceC431800Gpj LJIIIIZZ;
    public C0RVB LJIIIZ;
    public C0G6M LJIIJ;
    public IGenericTemplateRepository LJIIJJI;
    public IGenericTemplateResourceDownloader LJIIL;

    @Override // X.C0G8A
    public final DefaultStickerDataManager create() {
        C0G6K stickerRepositoryFactory = LIZ(this.LIZJ, this.LJ, this.LIZLLL, this.LJFF);
        AppCompatActivity activity = this.LIZ;
        C0G77 configure = this.LIZJ;
        InterfaceC431800Gpj interfaceC431800Gpj = this.LJIIIIZZ;
        C0RVB stickerState = this.LJIIIZ;
        C701480RWt c701480RWt = this.LJI;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(stickerRepositoryFactory, "stickerRepositoryFactory");
        Intrinsics.checkNotNullParameter(stickerState, "stickerState");
        return new DefaultStickerDataManager(activity, this.LIZIZ, configure, stickerRepositoryFactory, stickerState, interfaceC431800Gpj, c701480RWt);
    }

    public /* synthetic */ C0G87(AppCompatActivity appCompatActivity, ObjectContainer objectContainer, C0G77 c0g77, C0GDR c0gdr) {
        this(appCompatActivity, objectContainer, c0g77, C0G7I.LIZ, c0gdr, C0G8B.LIZ(appCompatActivity), null);
    }

    public C0G6K LIZ(C0G77 configure, C0GDR effectPlatform, InterfaceC1357870lKY musicFetcher, List defaultCategories) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(musicFetcher, "musicFetcher");
        Intrinsics.checkNotNullParameter(defaultCategories, "defaultCategories");
        C0G6K c0g6k = new C0G6K(configure, effectPlatform, musicFetcher, defaultCategories);
        C0RRS c0rrs = this.LJII;
        if (c0rrs != null) {
            c0g6k.LJFF = c0rrs;
        }
        C0G6M c0g6m = this.LJIIJ;
        if (c0g6m != null) {
            c0g6k.LJIIJJI = c0g6m;
        }
        IGenericTemplateRepository iGenericTemplateRepository = this.LJIIJJI;
        if (iGenericTemplateRepository != null) {
            c0g6k.LJIIL = iGenericTemplateRepository;
        } else {
            IGenericTemplateResourceDownloader iGenericTemplateResourceDownloader = this.LJIIL;
            if (iGenericTemplateResourceDownloader != null) {
                c0g6k.LJIILIIL = iGenericTemplateResourceDownloader;
            }
        }
        c0g6k.LJ = false;
        return c0g6k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0G87(AppCompatActivity activity, ObjectContainer objectContainer, C0G77 configure, InterfaceC1357870lKY musicFetcher, C0GDR effectPlatform, List<? extends EffectCategoryModel> defaultCategories, C701480RWt c701480RWt) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(musicFetcher, "musicFetcher");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(defaultCategories, "defaultCategories");
        this.LIZ = activity;
        this.LIZIZ = objectContainer;
        this.LIZJ = configure;
        this.LIZLLL = musicFetcher;
        this.LJ = effectPlatform;
        this.LJFF = defaultCategories;
        this.LJI = c701480RWt;
        this.LJIIIZ = new C0RW1();
    }
}
