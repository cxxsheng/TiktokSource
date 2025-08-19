package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.halfscreen.SearchResultActivityForDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gd5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177160gd5 implements InterfaceC1177200gd9<Boolean> {
    public Boolean LIZ;

    @Override // X.InterfaceC1177200gd9
    public final InterfaceC1177720gdz<Boolean> LIZ(C1177230gdC buildParams) {
        Intrinsics.checkNotNullParameter(buildParams, "buildParams");
        Context context = buildParams.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        final FragmentActivity fragmentActivity = (FragmentActivity) context;
        return new PropertyHolder<Boolean>() { // from class: X.0gcx
            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
            public final void LJIIIIZZ(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                FragmentActivity fragmentActivity2 = fragmentActivity;
                if (fragmentActivity2 != null) {
                    C1177160gd5 c1177160gd5 = this;
                    if (!fragmentActivity2.isFinishing() && !(fragmentActivity2 instanceof SearchResultActivityForDialog)) {
                        ECSearchHybridService.LIZ.getClass();
                        ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
                        boolean z = false;
                        if (eCSearchHybridServiceLIZ != null && eCSearchHybridServiceLIZ.LJJIJIIJI(fragmentActivity2)) {
                            return;
                        }
                        boolean zLIZ = C0Z8X.LIZ(fragmentActivity2);
                        if ((!SearchIterationCodeSettings.LIZIZ("fix_search_ambient_immersion_bar_repeat_call")) && Intrinsics.areEqual(Boolean.valueOf(zLIZ), c1177160gd5.LIZ)) {
                            return;
                        }
                        ImmersionBar immersionBarWith = ImmersionBar.with(fragmentActivity2);
                        if (zBooleanValue) {
                            z = zLIZ;
                        } else if (!zLIZ) {
                            z = true;
                        }
                        immersionBarWith.statusBarDarkFont(z);
                        immersionBarWith.init();
                        c1177160gd5.LIZ = Boolean.valueOf(zLIZ);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(Boolean.FALSE, Boolean.TRUE, null);
            }
        };
    }
}
