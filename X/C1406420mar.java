package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.extension.component.AbsCompilationComponent;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406420mar extends AbsCompilationComponent {
    public boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1406420mar(IDetailFeedContext<CompilationPageParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(View view, Bundle bundle) {
        String str;
        String previousPage;
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity fragmentActivityLIZ = LIZ();
        if (fragmentActivityLIZ != null) {
            C0YWH c0ywhLIZ = C0YWG.LIZ(fragmentActivityLIZ);
            MixVideoParam mixVideoParamLJI = LJI();
            if (mixVideoParamLJI == null || (str = mixVideoParamLJI.compilationEnterMethod) == null) {
                str = "default";
            }
            c0ywhLIZ.Yk1("compilation_enter_method", str);
            MixVideoParam mixVideoParamLJI2 = LJI();
            if (mixVideoParamLJI2 == null || (previousPage = mixVideoParamLJI2.getPreviousPage()) == null) {
                previousPage = "";
            }
            c0ywhLIZ.Yk1("previous_page", previousPage);
        }
        VerticalViewPager verticalViewPagerLJFF = getDetailFeedContext().getFeedContext().feedViewPagerContext().LJFF();
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            verticalViewPagerLJFF.LJIIIZ(new C1979607iR() { // from class: X.0mas
                @Override // X.C1979607iR, X.InterfaceC2287261EXx
                public final void onCurrentPageDataChanged() {
                    String mixCompilationPlayMethod;
                    CompilationPageParam compilationPageParamLJII;
                    HashMap<String, String> map;
                    CompilationPageParam compilationPageParamLJII2 = this.a.LJII();
                    String mixCompilationPlayMethod2 = null;
                    if (compilationPageParamLJII2 != null) {
                        mixCompilationPlayMethod = compilationPageParamLJII2.getMixCompilationPlayMethod();
                    } else {
                        mixCompilationPlayMethod = null;
                    }
                    if (!Intrinsics.areEqual(mixCompilationPlayMethod, "default")) {
                        CompilationPageParam compilationPageParamLJII3 = this.a.LJII();
                        if (compilationPageParamLJII3 != null) {
                            mixCompilationPlayMethod2 = compilationPageParamLJII3.getMixCompilationPlayMethod();
                        }
                        if (!Intrinsics.areEqual(mixCompilationPlayMethod2, "click")) {
                            CompilationPageParam compilationPageParamLJII4 = this.a.LJII();
                            if (compilationPageParamLJII4 != null && compilationPageParamLJII4.getMixCompilationPlayMethod() != null && (compilationPageParamLJII = this.a.LJII()) != null && (map = compilationPageParamLJII.extra) != null) {
                                map.put("mix_avoid_first_video_play", "others");
                            }
                            C1406420mar c1406420mar = this.a;
                            if (c1406420mar.e) {
                                CompilationPageParam compilationPageParamLJII5 = c1406420mar.LJII();
                                if (compilationPageParamLJII5 != null) {
                                    compilationPageParamLJII5.setMixCompilationPlayMethod("slide");
                                    return;
                                }
                                return;
                            }
                            CompilationPageParam compilationPageParamLJII6 = c1406420mar.LJII();
                            if (compilationPageParamLJII6 == null) {
                                return;
                            }
                            compilationPageParamLJII6.setMixCompilationPlayMethod("auto");
                        }
                    }
                }

                @Override // X.C1979607iR, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    if (i != 0) {
                        if (i == 1) {
                            this.a.e = true;
                            return;
                        }
                        return;
                    }
                    this.a.e = false;
                }
            });
        }
    }
}
