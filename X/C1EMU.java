package X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.android.livesdk.feed.IFeedRepository;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.reflect.KClass;

/* renamed from: X.1EMU, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EMU implements ViewModelProvider.Factory {
    public final IFeedRepository a;
    public final InterfaceC2284741EOf b;
    public long c;
    public InterfaceC2284561ENn d;
    public final Context e;
    public final InterfaceC2284591ENq f;
    public final C1ENN g;
    public final boolean h;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> cls) {
        if (cls.isAssignableFrom(C2284431ENa.class)) {
            return new C2284431ENa(this.a, this.d, this.f);
        }
        if (cls.isAssignableFrom(C1EN1.class)) {
            return new C1EN1(this.a, this.d, this.f);
        }
        if (cls.isAssignableFrom(C2284241EMh.class)) {
            return new C2284241EMh(this.a, this.d, this.b, this.f, this.g, this.c);
        }
        if (cls.isAssignableFrom(C302660Bmv.class)) {
            final InterfaceC2284741EOf interfaceC2284741EOf = this.b;
            final long j = this.c;
            final Context context = this.e;
            return new C0BJH(interfaceC2284741EOf, j, context) { // from class: X.0Bmv
                {
                    interfaceC2284741EOf.LIZLLL(j);
                    SharedPrefHelper.LIZJ(context, "ttlive_live_user").LJ("HAVE_SHOW_DISLIKE_GUIDE", false);
                }
            };
        }
        if (cls.isAssignableFrom(C1EMV.class)) {
            return new C1EMV();
        }
        if (cls.isAssignableFrom(C1EMH.class)) {
            return new C1EMH();
        }
        if (cls.isAssignableFrom(C2284471ENe.class)) {
            return new C2284471ENe(this.a, this.b.LIZJ(), this.h);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown model ");
        sb.append(cls.getName());
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public C1EMU(IFeedRepository iFeedRepository, C2284821EOn c2284821EOn, Context context, C1ENN c1enn, C1EN3 c1en3) {
        this.h = true;
        this.a = iFeedRepository;
        this.b = c2284821EOn;
        this.e = context;
        this.g = c1enn;
        this.f = c1en3;
    }

    public C1EMU(C1EO9 c1eo9, C2284821EOn c2284821EOn, Context context, C1EMW c1emw, C1EN3 c1en3, boolean z) {
        this(c1eo9, c2284821EOn, context, c1emw, c1en3);
        this.h = z;
    }
}
