package Y;

import X.C0S3R;
import X.C0S6C;
import X.C715290Ruu;
import X.HandlerC285110Azi;
import X.InterfaceC717640Ryh;
import X.RunnableC719190S2w;
import X.RunnableC719200S2x;
import X.RunnableC719210S2y;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ASListenerS0S0120000_17 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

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
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    public ASListenerS0S0120000_17(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: Type inference failed for: r0v39, types: [X.0S2y] */
    public static final void onScrollStateChanged$0(ASListenerS0S0120000_17 aSListenerS0S0120000_17, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C0S6C c0s6c = null;
        HandlerC285110Azi handlerC285110Azi = null;
        if (i != 0) {
            if (i == 1) {
                EditSubtitleScene editSubtitleScene = (EditSubtitleScene) aSListenerS0S0120000_17.l0;
                if (editSubtitleScene.k) {
                    aSListenerS0S0120000_17.z1 = true;
                }
                editSubtitleScene.pause();
                aSListenerS0S0120000_17.z2 = true;
                final EditSubtitleScene editSubtitleScene2 = (EditSubtitleScene) aSListenerS0S0120000_17.l0;
                editSubtitleScene2.f = new Runnable() { // from class: X.0S2y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int bottom;
                        HandlerC285110Azi handlerC285110Azi2 = null;
                        if (editSubtitleScene2.LLLILZLLLI().isShown() && editSubtitleScene2.LLLILZLLLI().getAdapter() != null) {
                            EditSubtitleScene.HighLightLayoutManager highLightLayoutManager = editSubtitleScene2.r;
                            if (highLightLayoutManager == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                                highLightLayoutManager = null;
                            }
                            int iFindFirstCompletelyVisibleItemPosition = highLightLayoutManager.findFirstCompletelyVisibleItemPosition();
                            if (iFindFirstCompletelyVisibleItemPosition != -1) {
                                if (iFindFirstCompletelyVisibleItemPosition != 0 && iFindFirstCompletelyVisibleItemPosition != 1) {
                                    int i2 = iFindFirstCompletelyVisibleItemPosition + 2;
                                    EditSubtitleScene.HighLightLayoutManager highLightLayoutManager2 = editSubtitleScene2.r;
                                    if (highLightLayoutManager2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                                        highLightLayoutManager2 = null;
                                    }
                                    iFindFirstCompletelyVisibleItemPosition = Math.min(i2, highLightLayoutManager2.getItemCount() - 1);
                                } else {
                                    EditSubtitleScene.HighLightLayoutManager highLightLayoutManager3 = editSubtitleScene2.r;
                                    if (highLightLayoutManager3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                                        highLightLayoutManager3 = null;
                                    }
                                    View viewFindViewByPosition = highLightLayoutManager3.findViewByPosition(iFindFirstCompletelyVisibleItemPosition);
                                    if (viewFindViewByPosition != null) {
                                        bottom = viewFindViewByPosition.getBottom();
                                    } else {
                                        bottom = 0;
                                    }
                                    FragmentActivity fragmentActivity = editSubtitleScene2.v;
                                    if (fragmentActivity == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                                        fragmentActivity = null;
                                    }
                                    if (bottom < ((int) UIUtils.dip2Px(fragmentActivity, 52.0f))) {
                                        int i3 = iFindFirstCompletelyVisibleItemPosition + 2;
                                        EditSubtitleScene.HighLightLayoutManager highLightLayoutManager4 = editSubtitleScene2.r;
                                        if (highLightLayoutManager4 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                                            highLightLayoutManager4 = null;
                                        }
                                        iFindFirstCompletelyVisibleItemPosition = Math.min(i3, highLightLayoutManager4.getItemCount() - 1);
                                    }
                                }
                                C0S6C c0s6c2 = editSubtitleScene2.s;
                                if (c0s6c2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                                    c0s6c2 = null;
                                }
                                if (!TextUtils.isEmpty(c0s6c2.a.get(iFindFirstCompletelyVisibleItemPosition).getText())) {
                                    C0S6C c0s6c3 = editSubtitleScene2.s;
                                    if (c0s6c3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                                        c0s6c3 = null;
                                    }
                                    c0s6c3.LLLLIL(iFindFirstCompletelyVisibleItemPosition);
                                }
                            }
                        }
                        HandlerC285110Azi handlerC285110Azi3 = editSubtitleScene2.E;
                        if (handlerC285110Azi3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
                        } else {
                            handlerC285110Azi2 = handlerC285110Azi3;
                        }
                        handlerC285110Azi2.post(this);
                    }
                };
                HandlerC285110Azi handlerC285110Azi2 = editSubtitleScene2.E;
                if (handlerC285110Azi2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
                } else {
                    handlerC285110Azi = handlerC285110Azi2;
                }
                RunnableC719210S2y runnableC719210S2y = ((EditSubtitleScene) aSListenerS0S0120000_17.l0).f;
                Intrinsics.checkNotNull(runnableC719210S2y);
                handlerC285110Azi.post(runnableC719210S2y);
                return;
            }
            return;
        }
        if (!aSListenerS0S0120000_17.z2) {
            return;
        }
        aSListenerS0S0120000_17.z2 = false;
        EditSubtitleScene editSubtitleScene3 = (EditSubtitleScene) aSListenerS0S0120000_17.l0;
        editSubtitleScene3.f = null;
        HandlerC285110Azi handlerC285110Azi3 = editSubtitleScene3.E;
        if (handlerC285110Azi3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
            handlerC285110Azi3 = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi3, null);
        C0S6C c0s6c2 = ((EditSubtitleScene) aSListenerS0S0120000_17.l0).s;
        if (c0s6c2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
            c0s6c2 = null;
        }
        int i2 = c0s6c2.c;
        if (i2 != -1) {
            EditSubtitleScene.HighLightLayoutManager highLightLayoutManager = ((EditSubtitleScene) aSListenerS0S0120000_17.l0).r;
            if (highLightLayoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                highLightLayoutManager = null;
            }
            highLightLayoutManager.smoothScrollToPosition(((EditSubtitleScene) aSListenerS0S0120000_17.l0).LLLILZLLLI(), new RecyclerView.State(), i2);
            MutableLiveData<C715290Ruu> mutableLiveData = ((EditSubtitleScene) aSListenerS0S0120000_17.l0).D;
            if (mutableLiveData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPreviewControlOpLiveData");
                mutableLiveData = null;
            }
            C0S3R c0s3r = ((EditSubtitleScene) aSListenerS0S0120000_17.l0).C;
            if (c0s3r == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCurrentPositionSource");
                c0s3r = null;
            }
            C0S6C c0s6c3 = ((EditSubtitleScene) aSListenerS0S0120000_17.l0).s;
            if (c0s6c3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
            } else {
                c0s6c = c0s6c3;
            }
            long startTime = c0s6c.a.get(i2).getStartTime() + 30;
            c0s3r.getClass();
            mutableLiveData.setValue(C715290Ruu.LIZLLL(startTime));
        }
        if (!aSListenerS0S0120000_17.z1) {
            return;
        }
        aSListenerS0S0120000_17.z1 = false;
        ((EditSubtitleScene) aSListenerS0S0120000_17.l0).LLLLLJLJLL();
    }

    /* JADX WARN: Type inference failed for: r0v50, types: [X.0S2x] */
    public static final void onScrollStateChanged$1(ASListenerS0S0120000_17 aSListenerS0S0120000_17, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C0S6C c0s6c = null;
        HandlerC285110Azi handlerC285110Azi = null;
        if (i != 0) {
            if (i == 1) {
                InterfaceC717640Ryh interfaceC717640Ryh = ((InfiniSubtitleSceneV2) aSListenerS0S0120000_17.l0).a;
                if (interfaceC717640Ryh == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                    interfaceC717640Ryh = null;
                }
                if (interfaceC717640Ryh.isPlaying()) {
                    aSListenerS0S0120000_17.z1 = true;
                }
                ((InfiniSubtitleSceneV2) aSListenerS0S0120000_17.l0).pause();
                aSListenerS0S0120000_17.z2 = true;
                final InfiniSubtitleSceneV2 infiniSubtitleSceneV2 = (InfiniSubtitleSceneV2) aSListenerS0S0120000_17.l0;
                infiniSubtitleSceneV2.e = new Runnable() { // from class: X.0S2x
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int bottom;
                        HandlerC285110Azi handlerC285110Azi2 = null;
                        if (infiniSubtitleSceneV2.LLLIIIIL().isShown() && infiniSubtitleSceneV2.LLLIIIIL().getAdapter() != null) {
                            InfiniSubtitleSceneV2.HighLightLayoutManager highLightLayoutManager = infiniSubtitleSceneV2.f13506m;
                            if (highLightLayoutManager == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                                highLightLayoutManager = null;
                            }
                            int iFindFirstCompletelyVisibleItemPosition = highLightLayoutManager.findFirstCompletelyVisibleItemPosition();
                            if (iFindFirstCompletelyVisibleItemPosition != -1) {
                                if (iFindFirstCompletelyVisibleItemPosition != 0 && iFindFirstCompletelyVisibleItemPosition != 1) {
                                    int i2 = iFindFirstCompletelyVisibleItemPosition + 2;
                                    InfiniSubtitleSceneV2.HighLightLayoutManager highLightLayoutManager2 = infiniSubtitleSceneV2.f13506m;
                                    if (highLightLayoutManager2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                                        highLightLayoutManager2 = null;
                                    }
                                    iFindFirstCompletelyVisibleItemPosition = Math.min(i2, highLightLayoutManager2.getItemCount() - 1);
                                } else {
                                    InfiniSubtitleSceneV2.HighLightLayoutManager highLightLayoutManager3 = infiniSubtitleSceneV2.f13506m;
                                    if (highLightLayoutManager3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                                        highLightLayoutManager3 = null;
                                    }
                                    View viewFindViewByPosition = highLightLayoutManager3.findViewByPosition(iFindFirstCompletelyVisibleItemPosition);
                                    if (viewFindViewByPosition != null) {
                                        bottom = viewFindViewByPosition.getBottom();
                                    } else {
                                        bottom = 0;
                                    }
                                    FragmentActivity fragmentActivity = infiniSubtitleSceneV2.r;
                                    if (fragmentActivity == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                                        fragmentActivity = null;
                                    }
                                    if (bottom < ((int) UIUtils.dip2Px(fragmentActivity, 52.0f))) {
                                        int i3 = iFindFirstCompletelyVisibleItemPosition + 2;
                                        InfiniSubtitleSceneV2.HighLightLayoutManager highLightLayoutManager4 = infiniSubtitleSceneV2.f13506m;
                                        if (highLightLayoutManager4 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                                            highLightLayoutManager4 = null;
                                        }
                                        iFindFirstCompletelyVisibleItemPosition = Math.min(i3, highLightLayoutManager4.getItemCount() - 1);
                                    }
                                }
                                C0S6C c0s6c2 = infiniSubtitleSceneV2.n;
                                if (c0s6c2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                                    c0s6c2 = null;
                                }
                                if (!TextUtils.isEmpty(c0s6c2.a.get(iFindFirstCompletelyVisibleItemPosition).getText())) {
                                    C0S6C c0s6c3 = infiniSubtitleSceneV2.n;
                                    if (c0s6c3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                                        c0s6c3 = null;
                                    }
                                    c0s6c3.LLLLIL(iFindFirstCompletelyVisibleItemPosition);
                                }
                            }
                        }
                        C1G59.LIZLLL(C1776250wDM.LIZIZ, "subtitle", "ScrollSyncRunnable.run");
                        HandlerC285110Azi handlerC285110Azi3 = infiniSubtitleSceneV2.x;
                        if (handlerC285110Azi3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
                        } else {
                            handlerC285110Azi2 = handlerC285110Azi3;
                        }
                        handlerC285110Azi2.postDelayed(this, 500L);
                    }
                };
                HandlerC285110Azi handlerC285110Azi2 = infiniSubtitleSceneV2.x;
                if (handlerC285110Azi2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
                } else {
                    handlerC285110Azi = handlerC285110Azi2;
                }
                RunnableC719200S2x runnableC719200S2x = ((InfiniSubtitleSceneV2) aSListenerS0S0120000_17.l0).e;
                Intrinsics.checkNotNull(runnableC719200S2x);
                handlerC285110Azi.post(runnableC719200S2x);
                return;
            }
            return;
        }
        if (!aSListenerS0S0120000_17.z2) {
            return;
        }
        aSListenerS0S0120000_17.z2 = false;
        InfiniSubtitleSceneV2 infiniSubtitleSceneV22 = (InfiniSubtitleSceneV2) aSListenerS0S0120000_17.l0;
        infiniSubtitleSceneV22.e = null;
        HandlerC285110Azi handlerC285110Azi3 = infiniSubtitleSceneV22.x;
        if (handlerC285110Azi3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
            handlerC285110Azi3 = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi3, null);
        C0S6C c0s6c2 = ((InfiniSubtitleSceneV2) aSListenerS0S0120000_17.l0).n;
        if (c0s6c2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
            c0s6c2 = null;
        }
        int i2 = c0s6c2.c;
        if (i2 != -1) {
            C0S6C c0s6c3 = ((InfiniSubtitleSceneV2) aSListenerS0S0120000_17.l0).n;
            if (c0s6c3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                c0s6c3 = null;
            }
            if (i2 < c0s6c3.a.size()) {
                InfiniSubtitleSceneV2.HighLightLayoutManager highLightLayoutManager = ((InfiniSubtitleSceneV2) aSListenerS0S0120000_17.l0).f13506m;
                if (highLightLayoutManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                    highLightLayoutManager = null;
                }
                highLightLayoutManager.smoothScrollToPosition(((InfiniSubtitleSceneV2) aSListenerS0S0120000_17.l0).LLLIIIIL(), new RecyclerView.State(), i2);
                InterfaceC717640Ryh interfaceC717640Ryh2 = ((InfiniSubtitleSceneV2) aSListenerS0S0120000_17.l0).a;
                if (interfaceC717640Ryh2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                    interfaceC717640Ryh2 = null;
                }
                C0S6C c0s6c4 = ((InfiniSubtitleSceneV2) aSListenerS0S0120000_17.l0).n;
                if (c0s6c4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                } else {
                    c0s6c = c0s6c4;
                }
                C715290Ruu c715290RuuLIZLLL = C715290Ruu.LIZLLL(c0s6c.a.get(i2).getStartTime() + 30);
                Intrinsics.checkNotNullExpressionValue(c715290RuuLIZLLL, "unskippableSeekTo(...)");
                interfaceC717640Ryh2.LIZIZ(c715290RuuLIZLLL);
            }
        }
        if (!aSListenerS0S0120000_17.z1) {
            return;
        }
        aSListenerS0S0120000_17.z1 = false;
        ((InfiniSubtitleSceneV2) aSListenerS0S0120000_17.l0).LLLJL();
        ((InfiniSubtitleSceneV2) aSListenerS0S0120000_17.l0).LLJJIJIIJIL();
    }

    /* JADX WARN: Type inference failed for: r0v43, types: [X.0S2w] */
    public static final void onScrollStateChanged$2(ASListenerS0S0120000_17 aSListenerS0S0120000_17, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C0S6C c0s6c = null;
        HandlerC285110Azi handlerC285110Azi = null;
        if (i != 0) {
            if (i == 1) {
                InterfaceC717640Ryh interfaceC717640Ryh = ((InfiniSubtitleScene) aSListenerS0S0120000_17.l0).a;
                if (interfaceC717640Ryh == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                    interfaceC717640Ryh = null;
                }
                if (interfaceC717640Ryh.isPlaying()) {
                    aSListenerS0S0120000_17.z1 = true;
                }
                ((InfiniSubtitleScene) aSListenerS0S0120000_17.l0).pause();
                aSListenerS0S0120000_17.z2 = true;
                final InfiniSubtitleScene infiniSubtitleScene = (InfiniSubtitleScene) aSListenerS0S0120000_17.l0;
                infiniSubtitleScene.e = new Runnable() { // from class: X.0S2w
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int bottom;
                        HandlerC285110Azi handlerC285110Azi2 = null;
                        if (infiniSubtitleScene.LLLIIIIL().isShown() && infiniSubtitleScene.LLLIIIIL().getAdapter() != null) {
                            InfiniSubtitleScene.HighLightLayoutManager highLightLayoutManager = infiniSubtitleScene.f13498m;
                            if (highLightLayoutManager == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                                highLightLayoutManager = null;
                            }
                            int iFindFirstCompletelyVisibleItemPosition = highLightLayoutManager.findFirstCompletelyVisibleItemPosition();
                            if (iFindFirstCompletelyVisibleItemPosition != -1) {
                                if (iFindFirstCompletelyVisibleItemPosition != 0 && iFindFirstCompletelyVisibleItemPosition != 1) {
                                    int i2 = iFindFirstCompletelyVisibleItemPosition + 2;
                                    InfiniSubtitleScene.HighLightLayoutManager highLightLayoutManager2 = infiniSubtitleScene.f13498m;
                                    if (highLightLayoutManager2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                                        highLightLayoutManager2 = null;
                                    }
                                    iFindFirstCompletelyVisibleItemPosition = Math.min(i2, highLightLayoutManager2.getItemCount() - 1);
                                } else {
                                    InfiniSubtitleScene.HighLightLayoutManager highLightLayoutManager3 = infiniSubtitleScene.f13498m;
                                    if (highLightLayoutManager3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                                        highLightLayoutManager3 = null;
                                    }
                                    View viewFindViewByPosition = highLightLayoutManager3.findViewByPosition(iFindFirstCompletelyVisibleItemPosition);
                                    if (viewFindViewByPosition != null) {
                                        bottom = viewFindViewByPosition.getBottom();
                                    } else {
                                        bottom = 0;
                                    }
                                    FragmentActivity fragmentActivity = infiniSubtitleScene.r;
                                    if (fragmentActivity == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                                        fragmentActivity = null;
                                    }
                                    if (bottom < ((int) UIUtils.dip2Px(fragmentActivity, 52.0f))) {
                                        int i3 = iFindFirstCompletelyVisibleItemPosition + 2;
                                        InfiniSubtitleScene.HighLightLayoutManager highLightLayoutManager4 = infiniSubtitleScene.f13498m;
                                        if (highLightLayoutManager4 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                                            highLightLayoutManager4 = null;
                                        }
                                        iFindFirstCompletelyVisibleItemPosition = Math.min(i3, highLightLayoutManager4.getItemCount() - 1);
                                    }
                                }
                                C0S6C c0s6c2 = infiniSubtitleScene.n;
                                if (c0s6c2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                                    c0s6c2 = null;
                                }
                                if (!TextUtils.isEmpty(c0s6c2.a.get(iFindFirstCompletelyVisibleItemPosition).getText())) {
                                    C0S6C c0s6c3 = infiniSubtitleScene.n;
                                    if (c0s6c3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                                        c0s6c3 = null;
                                    }
                                    c0s6c3.LLLLIL(iFindFirstCompletelyVisibleItemPosition);
                                }
                            }
                        }
                        C1G59.LIZLLL(C1776250wDM.LIZIZ, "subtitle", "ScrollSyncRunnable.run");
                        HandlerC285110Azi handlerC285110Azi3 = infiniSubtitleScene.w;
                        if (handlerC285110Azi3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
                        } else {
                            handlerC285110Azi2 = handlerC285110Azi3;
                        }
                        handlerC285110Azi2.postDelayed(this, 500L);
                    }
                };
                HandlerC285110Azi handlerC285110Azi2 = infiniSubtitleScene.w;
                if (handlerC285110Azi2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
                } else {
                    handlerC285110Azi = handlerC285110Azi2;
                }
                RunnableC719190S2w runnableC719190S2w = ((InfiniSubtitleScene) aSListenerS0S0120000_17.l0).e;
                Intrinsics.checkNotNull(runnableC719190S2w);
                handlerC285110Azi.post(runnableC719190S2w);
                return;
            }
            return;
        }
        if (!aSListenerS0S0120000_17.z2) {
            return;
        }
        aSListenerS0S0120000_17.z2 = false;
        InfiniSubtitleScene infiniSubtitleScene2 = (InfiniSubtitleScene) aSListenerS0S0120000_17.l0;
        infiniSubtitleScene2.e = null;
        HandlerC285110Azi handlerC285110Azi3 = infiniSubtitleScene2.w;
        if (handlerC285110Azi3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
            handlerC285110Azi3 = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi3, null);
        C0S6C c0s6c2 = ((InfiniSubtitleScene) aSListenerS0S0120000_17.l0).n;
        if (c0s6c2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
            c0s6c2 = null;
        }
        int i2 = c0s6c2.c;
        if (i2 != -1) {
            InfiniSubtitleScene.HighLightLayoutManager highLightLayoutManager = ((InfiniSubtitleScene) aSListenerS0S0120000_17.l0).f13498m;
            if (highLightLayoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                highLightLayoutManager = null;
            }
            highLightLayoutManager.smoothScrollToPosition(((InfiniSubtitleScene) aSListenerS0S0120000_17.l0).LLLIIIIL(), new RecyclerView.State(), i2);
            InterfaceC717640Ryh interfaceC717640Ryh2 = ((InfiniSubtitleScene) aSListenerS0S0120000_17.l0).a;
            if (interfaceC717640Ryh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                interfaceC717640Ryh2 = null;
            }
            C0S6C c0s6c3 = ((InfiniSubtitleScene) aSListenerS0S0120000_17.l0).n;
            if (c0s6c3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
            } else {
                c0s6c = c0s6c3;
            }
            C715290Ruu c715290RuuLIZLLL = C715290Ruu.LIZLLL(c0s6c.a.get(i2).getStartTime() + 30);
            Intrinsics.checkNotNullExpressionValue(c715290RuuLIZLLL, "unskippableSeekTo(...)");
            interfaceC717640Ryh2.LIZIZ(c715290RuuLIZLLL);
        }
        if (!aSListenerS0S0120000_17.z1) {
            return;
        }
        aSListenerS0S0120000_17.z1 = false;
        ((InfiniSubtitleScene) aSListenerS0S0120000_17.l0).LLLJL();
        ((InfiniSubtitleScene) aSListenerS0S0120000_17.l0).LLJJIJIIJIL();
    }
}
