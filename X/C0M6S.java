package X;

import X.C0M6O;
import X.C0M6S;
import X.C0M6Y;
import X.C0MD1;
import android.content.Context;
import android.database.Cursor;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.abtest.IMAlbumSupportScrollMultiChooseSetting;
import com.ss.android.ugc.aweme.im.abtest.ImMediaDataSetting;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.Mode;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ExtentionsKt;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.fastscroll.ImFastScrollRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0M6S, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M6S implements C0M6G {
    public C0M6O LIZ;
    public MediaChooseViewModel2 LIZIZ;
    public RecyclerView LIZJ;

    @Override // X.C0M6G
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> LIZ() {
        return this.LIZ;
    }

    @Override // X.C0M6G
    public final void notifyDataSetChanged() {
        C566920M5f.LIZ("notifyDataSetChanged start");
        C0M6O c0m6o = this.LIZ;
        if (c0m6o != null) {
            c0m6o.notifyDataSetChanged();
        }
    }

    @Override // X.C0M6G
    public final void LJFF(Cursor cursor) {
        C566920M5f.LIZ("swapDataCursor start");
        C559630LqQ.LJFF("error happen swapDataCursor", false, false, false, 14);
    }

    @Override // X.C0M6G
    public final void LIZJ(final C0M6Y c0m6y) {
        Integer numValueOf;
        MediaChooseParameters mediaChooseParameters;
        C566920M5f.LIZ("initMultiScrollView start");
        MediaChooseViewModel2 mediaChooseViewModel2 = this.LIZIZ;
        if (mediaChooseViewModel2 != null && (mediaChooseParameters = mediaChooseViewModel2.f) != null) {
            numValueOf = Integer.valueOf(mediaChooseParameters.getScene());
        } else {
            numValueOf = null;
        }
        if (!IMAlbumSupportScrollMultiChooseSetting.LIZ(numValueOf)) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_ALBUM;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initMultiScrollView isSupport false, scene ");
            sb.append(numValueOf);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA_ALBUM;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initMultiScrollView isSupport true,scene ");
        sb2.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        final C0MD1 c0md1 = new C0MD1();
        RecyclerView recyclerView = this.LIZJ;
        if (recyclerView != null) {
            recyclerView.addOnItemTouchListener(c0md1);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C0M6O c0m6o = this.LIZ;
        if (c0m6o != null) {
            c0m6o.g = new InterfaceC560750LsE() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.AlbumListToolsAdapterImpl$initMultiScrollViewInner$1
                @Override // X.InterfaceC560750LsE
                public final void LIZ(Cursor cursor, int i, MediaModel data) {
                    boolean zWl1;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    MediaChooseViewModel2 mediaChooseViewModel22 = this.LIZIZ;
                    if (mediaChooseViewModel22 != null) {
                        zWl1 = mediaChooseViewModel22.wl1(data);
                    } else {
                        zWl1 = false;
                    }
                    booleanRef2.element = !zWl1;
                    IMModuleTag iMModuleTag3 = IMModuleTag.IM_MEDIA_ALBUM;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("adapter onLongClick position ");
                    sb3.append(i);
                    sb3.append(" curIsSelectMode ");
                    sb3.append(booleanRef.element);
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                    MediaChooseViewModel2 mediaChooseViewModel23 = this.LIZIZ;
                    if (mediaChooseViewModel23 != null) {
                        mediaChooseViewModel23.Bl1(data, booleanRef.element, AFLambdaS367S0000000_13.get$arr$(129));
                    }
                    C0MD1 c0md12 = c0md1;
                    c0md12.a = true;
                    c0md12.b = i;
                    c0md12.c = i;
                    c0md12.d = i;
                    c0md12.e = i;
                    C0M6Y c0m6y2 = c0m6y;
                    if (c0m6y2 != null) {
                        c0m6y2.LIZ(false);
                    }
                }
            };
        }
        c0md1.f1666m = new InterfaceC567450M7g() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.AlbumListToolsAdapterImpl$initMultiScrollViewInner$2
            @Override // X.InterfaceC567450M7g
            public final void LIZIZ() {
                C0M6Y c0m6y2 = c0m6y;
                if (c0m6y2 != null) {
                    c0m6y2.LIZ(true);
                }
            }

            @Override // X.InterfaceC567450M7g
            public final void LIZJ(int i, int i2, boolean z) {
                boolean zWl1;
                IMModuleTag iMModuleTag3 = IMModuleTag.IM_MEDIA_ALBUM;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("start ");
                sb3.append(i);
                sb3.append(" end ");
                sb3.append(i2);
                sb3.append(" isSelected ");
                sb3.append(z);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                int i3 = i2 + 1;
                while (i < i3) {
                    C0M6O c0m6o2 = this.LIZ;
                    if (c0m6o2 != null) {
                        MediaModel mediaModel = (MediaModel) CollectionsKt___CollectionsKt.getOrNull(c0m6o2.e, i);
                        boolean z2 = false;
                        if (mediaModel != null && !mediaModel.isPartPermissionHeader()) {
                            C0M6S c0m6s = this;
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            MediaChooseViewModel2 mediaChooseViewModel22 = c0m6s.LIZIZ;
                            if (mediaChooseViewModel22 != null) {
                                zWl1 = mediaChooseViewModel22.wl1(mediaModel);
                            } else {
                                zWl1 = false;
                            }
                            if (booleanRef2.element ? z || !zWl1 : !zWl1) {
                                z2 = true;
                            }
                            IMModuleTag iMModuleTag4 = IMModuleTag.IM_MEDIA_ALBUM;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("selectMedia status ");
                            sb4.append(z2);
                            sb4.append(" curIsSelectMode ");
                            sb4.append(booleanRef2.element);
                            sb4.append(' ');
                            sb4.append(i);
                            sb4.append(' ');
                            sb4.append(mediaModel);
                            IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
                            MediaChooseViewModel2 mediaChooseViewModel23 = c0m6s.LIZIZ;
                            if (mediaChooseViewModel23 != null) {
                                mediaChooseViewModel23.Bl1(mediaModel, z2, AFLambdaS365S0000000_12.get$arr$(364));
                            }
                        }
                    }
                    i++;
                }
            }
        };
    }

    @Override // X.C0M6G
    public final void LIZIZ(List mediaList) {
        String strLIZ;
        MediaAlbum2 value;
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        if (this.LIZIZ == null) {
            C559630LqQ.LJFF("setMediaList error", false, false, false, 14);
            return;
        }
        C0M6O c0m6o = this.LIZ;
        if (c0m6o == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshData origin size ");
        sb.append(((ArrayList) c0m6o.e).size());
        C566920M5f.LIZ(StringBuilderCache.release(sb));
        NextLiveData<MediaAlbum2> nextLiveDataTl1 = c0m6o.b.tl1();
        if (nextLiveDataTl1 != null && (value = nextLiveDataTl1.getValue()) != null) {
            strLIZ = value.LIZ(c0m6o.a);
        } else {
            strLIZ = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("refreshData albumName ");
        sb2.append(strLIZ);
        sb2.append(" cur mode ");
        sb2.append(c0m6o.c);
        sb2.append(" new size ");
        sb2.append(mediaList.size());
        C566920M5f.LIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = c0m6o.b.e;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append('[');
        sb4.append(strLIZ);
        sb4.append(' ');
        sb4.append(c0m6o.c);
        sb4.append(' ');
        sb4.append(mediaList.size());
        sb4.append("],");
        sb3.append(StringBuilderCache.release(sb4));
        ((ArrayList) c0m6o.e).clear();
        ((ArrayList) c0m6o.e).addAll(mediaList);
        c0m6o.notifyDataSetChanged();
    }

    @Override // X.C0M6G
    public final void LJ(Mode mode, FragmentManager fragmentManager) {
        Mode mode2;
        C566920M5f.LIZ("initAdapter start");
        C0M6O c0m6o = this.LIZ;
        if (c0m6o != null) {
            c0m6o.setHasStableIds(true);
            c0m6o.c = mode;
            c0m6o.b.sl1();
            c0m6o.f = fragmentManager;
            MediaChooseViewModel2 mediaChooseViewModel2 = c0m6o.b;
            if (mode == null) {
                mode2 = Mode.ALL;
            } else {
                mode2 = mode;
            }
            List<MediaModel> listRl1 = mediaChooseViewModel2.rl1(mode2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initAdapter start mode ");
            sb.append(mode);
            sb.append(" mediaList size ");
            sb.append(listRl1.size());
            C566920M5f.LIZ(StringBuilderCache.release(sb));
            LIZIZ(listRl1);
        }
    }

    @Override // X.C0M6G
    public final void LIZLLL(Context context, MediaChooseViewModel2 viewModel, ImFastScrollRecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C566920M5f.LIZ("initAdapter init");
        this.LIZIZ = viewModel;
        this.LIZJ = recyclerView;
        C0M6W c0m6wLIZIZ = ImMediaDataSetting.LIZIZ();
        if (c0m6wLIZIZ.LJIILJJIL()) {
            C566920M5f.LIZ("optRvConfig start");
            final RecyclerView recyclerView2 = this.LIZJ;
            if (recyclerView2 != null) {
                RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.setItemPrefetchEnabled(true);
                }
                recyclerView2.getRecycledViewPool().setMaxRecycledViews(2, c0m6wLIZIZ.LIZIZ());
                recyclerView2.getRecycledViewPool().setMaxRecycledViews(1, c0m6wLIZIZ.LIZIZ());
                recyclerView2.setItemViewCacheSize(c0m6wLIZIZ.LIZLLL());
                recyclerView2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0M6Z
                    public VelocityTracker a;
                    public boolean b = true;

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrollStateChanged(RecyclerView recyclerView3, int i) {
                        LinearLayoutManager linearLayoutManager;
                        Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                        if (i == 0) {
                            RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
                            if ((layoutManager2 instanceof GridLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager2) != null) {
                                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                                LLJJIJIL(iFindLastVisibleItemPosition, iFindLastVisibleItemPosition + 10, "onScrollState-onIdle");
                                LLJJIJIL(iFindFirstVisibleItemPosition - 10, iFindFirstVisibleItemPosition, "onScrollState-onIdle");
                            }
                            VelocityTracker velocityTracker = this.a;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                this.a = null;
                            }
                            this.b = true;
                        }
                    }

                    public final void LLJJIJIL(int i, int i2, String str) {
                        MediaModel mediaModel;
                        C0M6O c0m6o = this.LIZ;
                        if (c0m6o != null && c0m6o.getItemCount() > 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("prefetchRange start ");
                            sb.append(i);
                            sb.append(' ');
                            sb.append(i2);
                            sb.append(' ');
                            sb.append(str);
                            C566920M5f.LIZ(StringBuilderCache.release(sb));
                            if (i > i2) {
                                return;
                            }
                            while (true) {
                                C0M6O c0m6o2 = this.LIZ;
                                if (c0m6o2 != null && (mediaModel = (MediaModel) CollectionsKt___CollectionsKt.getOrNull(c0m6o2.e, i)) != null && !mediaModel.isPartPermissionHeader()) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("prefetchRange position ");
                                    sb2.append(i);
                                    C566920M5f.LIZ(StringBuilderCache.release(sb2));
                                    ExtentionsKt.LJI(mediaModel, str);
                                }
                                if (i != i2) {
                                    i++;
                                } else {
                                    return;
                                }
                            }
                        }
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrolled(RecyclerView recyclerView3, int i, int i2) {
                        float yVelocity;
                        LinearLayoutManager linearLayoutManager;
                        int i3;
                        Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                        if (this.b) {
                            return;
                        }
                        if (this.a == null) {
                            this.a = VelocityTracker.obtain();
                        }
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 2, i, i2, 0);
                        VelocityTracker velocityTracker = this.a;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEventObtain);
                        }
                        motionEventObtain.recycle();
                        VelocityTracker velocityTracker2 = this.a;
                        if (velocityTracker2 != null) {
                            velocityTracker2.computeCurrentVelocity(1000);
                        }
                        VelocityTracker velocityTracker3 = this.a;
                        if (velocityTracker3 != null) {
                            yVelocity = velocityTracker3.getYVelocity();
                        } else {
                            yVelocity = 0.0f;
                        }
                        float fAbs = Math.abs(yVelocity);
                        RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
                        if ((layoutManager2 instanceof GridLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager2) != null) {
                            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("dy ");
                            sb.append(i2);
                            sb.append(" velocityY ");
                            sb.append(fAbs);
                            sb.append(" fist ");
                            sb.append(iFindFirstVisibleItemPosition);
                            sb.append(" last ");
                            sb.append(iFindLastVisibleItemPosition);
                            C566920M5f.LIZ(StringBuilderCache.release(sb));
                            if (fAbs > 5000.0f) {
                                i3 = 8;
                            } else if (fAbs <= 3000.0f) {
                                return;
                            } else {
                                i3 = 5;
                            }
                            if (i2 > 0) {
                                LLJJIJIL(iFindLastVisibleItemPosition, i3 + iFindLastVisibleItemPosition, "onScrollState-onScrolled");
                            } else {
                                LLJJIJIL(iFindFirstVisibleItemPosition - i3, iFindFirstVisibleItemPosition, "onScrollState-onScrolled");
                            }
                            this.b = false;
                        }
                    }
                });
            }
        }
        this.LIZ = new C0M6O(context, viewModel, recyclerView);
    }
}
