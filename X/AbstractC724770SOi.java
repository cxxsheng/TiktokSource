package X;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.theme.resource.Position;
import com.ss.ugc.android.editor.base.view.CircleSeekBar;
import com.ss.ugc.android.editor.base.view.MutexSeekBar;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment;
import com.ss.ugc.android.editor.components.base.resourceview.ResourceListView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SOi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC724770SOi<VM extends BaseEditorViewModel> extends ResourcePanelFragment<VM> {
    public Map<Integer, View> j = new LinkedHashMap();
    public ResourceListView k;

    public abstract void CV();

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/ugc/android/editor/components/base/resourcepanel/SinglePageFragment";
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SinglePageFragment";
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment
    public final int xV() {
        return R.layout.__res_0x7f0d0f60;
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public final void _$_clearFindViewByIdCache() {
        this.j.clear();
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment
    public final void zV() {
        C0SOS c0sos = this.d;
        if (c0sos == null || c0sos.LJI) {
            return;
        }
        CV();
    }

    public final void BV() {
        C0SOS c0sos = this.d;
        if (c0sos != null) {
            C724780SOj c724780SOj = c0sos.LJFF;
            if (c724780SOj.LIZ) {
                ((TextView) _$_findCachedViewById(R.id.v52)).setText(c724780SOj.LIZIZ);
            } else {
                _$_findCachedViewById(R.id.v52).setVisibility(8);
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone((ConstraintLayout) _$_findCachedViewById(R.id.v51));
                constraintSet.connect(R.id.v5w, 6, R.id.v51, 6);
                constraintSet.connect(R.id.v5w, 7, R.id.v51, 7);
                constraintSet.connect(R.id.v5y, 6, R.id.v51, 6);
                constraintSet.connect(R.id.v5y, 7, R.id.v51, 7);
                constraintSet.applyTo((ConstraintLayout) _$_findCachedViewById(R.id.v51));
            }
            if (c724780SOj.LJIIIZ) {
                _$_findCachedViewById(R.id._0cb_res_0x7f0aabc2).setVisibility(0);
                _$_findCachedViewById(R.id._0cc_res_0x7f0aabc3).setVisibility(0);
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                if (c724780SOj.LIZJ) {
                    _$_findCachedViewById(R.id.v5v).setVisibility(8);
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, c724780SOj.LJ);
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, c724780SOj.LJFF);
                    MutexSeekBar mutexSeekBar = (MutexSeekBar) _$_findCachedViewById(R.id.v5y);
                    mutexSeekBar.j = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                    mutexSeekBar.k = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
                    mutexSeekBar.postInvalidate();
                    ((MutexSeekBar) _$_findCachedViewById(R.id.v5y)).setProcessTextPosition(c724780SOj.LJII);
                    return;
                }
                _$_findCachedViewById(R.id.v5y).setVisibility(8);
                ((CircleSeekBar) _$_findCachedViewById(R.id.v5v)).setProcessLineColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, c724780SOj.LIZLLL));
                ((CircleSeekBar) _$_findCachedViewById(R.id.v5v)).setProcessTextPosition(c724780SOj.LJII);
                ((CircleSeekBar) _$_findCachedViewById(R.id.v5v)).LIZJ(c724780SOj.LJIIIIZZ.getFirst().intValue(), c724780SOj.LJIIIIZZ.getSecond().intValue());
            }
        }
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public final View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.j.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.j.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        View view_$_findCachedViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C0SOS c0sos = this.d;
        if (c0sos != null) {
            if (c0sos.LJI) {
                FragmentActivity activity = getActivity();
                ResourceListView resourceListView = null;
                if (activity != null) {
                    this.k = new ResourceListView(activity, null, 6);
                }
                if (c0sos.LJ && (view_$_findCachedViewById = _$_findCachedViewById(R.id.v51)) != null) {
                    view_$_findCachedViewById.setVisibility(4);
                }
                if (c0sos.LJ) {
                    BV();
                    C0SOS c0sos2 = this.d;
                    if (c0sos2 != null) {
                        C724780SOj c724780SOj = c0sos2.LJFF;
                        ResourceListView resourceListView2 = this.k;
                        if (resourceListView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("resourceListView");
                            resourceListView2 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(resourceListView2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                        if (c724780SOj.LJI == Position.DOWN) {
                            ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.yfg);
                            ResourceListView resourceListView3 = this.k;
                            if (resourceListView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("resourceListView");
                            } else {
                                resourceListView = resourceListView3;
                            }
                            viewGroup.addView(resourceListView, 0);
                        } else {
                            ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id.yfg);
                            ResourceListView resourceListView4 = this.k;
                            if (resourceListView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("resourceListView");
                            } else {
                                resourceListView = resourceListView4;
                            }
                            viewGroup2.addView(resourceListView, 1);
                        }
                    }
                } else {
                    _$_findCachedViewById(R.id.v51).setVisibility(8);
                    ResourceListView resourceListView5 = this.k;
                    if (resourceListView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("resourceListView");
                        resourceListView5 = null;
                    }
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.topMargin = C0SW2.LIZ(15.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(resourceListView5, layoutParams);
                    ViewGroup viewGroup3 = (ViewGroup) _$_findCachedViewById(R.id.yfg);
                    ResourceListView resourceListView6 = this.k;
                    if (resourceListView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("resourceListView");
                    } else {
                        resourceListView = resourceListView6;
                    }
                    viewGroup3.addView(resourceListView);
                }
            } else if (c0sos.LJ) {
                BV();
            } else {
                _$_findCachedViewById(R.id.v51).setVisibility(8);
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.yfg), new View.OnTouchListener() { // from class: X.0SOk
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
    }
}
