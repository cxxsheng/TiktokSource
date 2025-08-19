package X;

import X.C0M6P;
import X.C0M6R;
import X.C0M6U;
import X.C0M6Y;
import X.C0MD1;
import X.C566920M5f;
import android.content.Context;
import android.database.Cursor;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.abtest.IMAlbumSupportScrollMultiChooseSetting;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.Mode;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.fastscroll.ImFastScrollRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0M6R, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M6R implements C0M6G {
    public C0M6U LIZ;
    public Cursor LIZIZ;
    public MediaChooseViewModel2 LIZJ;
    public RecyclerView LIZLLL;

    @Override // X.C0M6G
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> LIZ() {
        return this.LIZ;
    }

    @Override // X.C0M6G
    public final void notifyDataSetChanged() {
        C0M6U c0m6u = this.LIZ;
        if (c0m6u != null) {
            c0m6u.notifyDataSetChanged();
        }
    }

    @Override // X.C0M6G
    public final void LIZIZ(List mediaList) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        C559630LqQ.LJFF("error happen setMediaList", false, false, false, 14);
    }

    public final void LJI(C0M6U c0m6u) {
        MediaChooseViewModel2 mediaChooseViewModel2;
        if (c0m6u instanceof C0M6P) {
            C0M6P c0m6p = (C0M6P) c0m6u;
            MediaChooseViewModel2 mediaChooseViewModel22 = this.LIZJ;
            boolean z = true;
            if (mediaChooseViewModel22 == null || !mediaChooseViewModel22.sl1() || (mediaChooseViewModel2 = this.LIZJ) == null || !mediaChooseViewModel2.s) {
                z = false;
            }
            c0m6p.k = z;
        }
    }

    @Override // X.C0M6G
    public final void LJFF(Cursor cursor) {
        LJI(this.LIZ);
        if (this.LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MixMediaChooseFragment swapCursor cursor = ");
            sb.append(cursor);
            MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb));
            C0M6U c0m6u = this.LIZ;
            if (c0m6u != null) {
                c0m6u.LLLLLJIL(cursor);
                return;
            }
            return;
        }
        this.LIZIZ = cursor;
    }

    @Override // X.C0M6G
    public final void LIZJ(final C0M6Y c0m6y) {
        Integer numValueOf;
        MediaChooseParameters mediaChooseParameters;
        MediaChooseViewModel2 mediaChooseViewModel2 = this.LIZJ;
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
        RecyclerView recyclerView = this.LIZLLL;
        if (recyclerView != null) {
            recyclerView.addOnItemTouchListener(c0md1);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C0M6U c0m6u = this.LIZ;
        if (c0m6u != null) {
            c0m6u.i = new InterfaceC560750LsE() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.AlbumListAdapterCursorImpl$initMultiScrollViewInner$1
                @Override // X.InterfaceC560750LsE
                public final void LIZ(Cursor cursor, int i, MediaModel data) {
                    boolean zWl1;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    MediaChooseViewModel2 mediaChooseViewModel22 = this.LIZJ;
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
                    MediaChooseViewModel2 mediaChooseViewModel23 = this.LIZJ;
                    if (mediaChooseViewModel23 != null) {
                        mediaChooseViewModel23.Bl1(data, booleanRef.element, AFLambdaS367S0000000_13.get$arr$(128));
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
        c0md1.f1666m = new InterfaceC567450M7g() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.AlbumListAdapterCursorImpl$initMultiScrollViewInner$2
            @Override // X.InterfaceC567450M7g
            public final void LIZIZ() {
                C0M6Y c0m6y2 = c0m6y;
                if (c0m6y2 != null) {
                    c0m6y2.LIZ(true);
                }
            }

            @Override // X.InterfaceC567450M7g
            public final void LIZJ(int i, int i2, boolean z) {
                Cursor cursor;
                MediaChooseViewModel2 mediaChooseViewModel22;
                boolean zWl1;
                boolean z2;
                C0M6P c0m6p;
                IMModuleTag iMModuleTag3 = IMModuleTag.IM_MEDIA_ALBUM;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("start ");
                sb3.append(i);
                sb3.append(" end ");
                sb3.append(i2);
                sb3.append(" isSelected ");
                sb3.append(z);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                C0M6U c0m6u2 = this.LIZ;
                if ((c0m6u2 instanceof C0M6P) && (c0m6p = (C0M6P) c0m6u2) != null && c0m6p.k) {
                    i = Math.max(i - 1, 0);
                    i2 = Math.max(i2 - 1, 0);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("startIndex ");
                sb4.append(i);
                sb4.append(" endIndex ");
                sb4.append(i2);
                C566920M5f.LIZ(StringBuilderCache.release(sb4));
                int i3 = i2 + 1;
                while (i < i3) {
                    C0M6R c0m6r = this;
                    C0M6U c0m6u3 = c0m6r.LIZ;
                    if (c0m6u3 != null) {
                        Ref.BooleanRef booleanRef2 = booleanRef;
                        int iLLLLIL = c0m6u3.LLLLIL(i);
                        C0M6U c0m6u4 = c0m6r.LIZ;
                        if (c0m6u4 != null) {
                            c0m6u4.LLLLLIL(iLLLLIL);
                        }
                        C0M6U c0m6u5 = c0m6r.LIZ;
                        if (c0m6u5 != null && (cursor = c0m6u5.a) != null && (mediaChooseViewModel22 = c0m6r.LIZJ) != null) {
                            MediaModel mediaModelPl1 = mediaChooseViewModel22.pl1(cursor);
                            MediaChooseViewModel2 mediaChooseViewModel23 = c0m6r.LIZJ;
                            if (mediaChooseViewModel23 != null) {
                                zWl1 = mediaChooseViewModel23.wl1(mediaModelPl1);
                            } else {
                                zWl1 = false;
                            }
                            if (booleanRef2.element ? z || !zWl1 : !zWl1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            IMModuleTag iMModuleTag4 = IMModuleTag.IM_MEDIA_ALBUM;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("selectMedia status ");
                            sb5.append(z2);
                            sb5.append(" curIsSelectMode ");
                            sb5.append(booleanRef2.element);
                            sb5.append(' ');
                            sb5.append(i);
                            sb5.append(' ');
                            sb5.append(mediaModelPl1);
                            IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb5), null);
                            MediaChooseViewModel2 mediaChooseViewModel24 = c0m6r.LIZJ;
                            if (mediaChooseViewModel24 != null) {
                                mediaChooseViewModel24.Bl1(mediaModelPl1, z2, AFLambdaS365S0000000_12.get$arr$(363));
                            }
                        }
                    }
                    i++;
                }
            }
        };
    }

    @Override // X.C0M6G
    public final void LJ(Mode mode, FragmentManager fragmentManager) {
        MediaChooseViewModel2 mediaChooseViewModel2;
        NextLiveData<Cursor> nextLiveData;
        C0M6U c0m6u = this.LIZ;
        if (c0m6u != null) {
            c0m6u.setHasStableIds(true);
            c0m6u.c = mode;
            LJI(this.LIZ);
            Cursor value = this.LIZIZ;
            if (value != null || ((mediaChooseViewModel2 = this.LIZJ) != null && (nextLiveData = mediaChooseViewModel2.l) != null && (value = nextLiveData.getValue()) != null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initView swapCursor c = ");
                sb.append(value);
                MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb));
                c0m6u.LLLLLJIL(value);
            }
            c0m6u.h = fragmentManager;
        }
    }

    @Override // X.C0M6G
    public final void LIZLLL(Context context, MediaChooseViewModel2 viewModel, ImFastScrollRecyclerView recyclerView) {
        C0M6U c0m6u;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZJ = viewModel;
        this.LIZLLL = recyclerView;
        if (viewModel.sl1()) {
            c0m6u = new C0M6P(viewModel, recyclerView);
        } else {
            c0m6u = new C0M6U(viewModel, recyclerView);
        }
        this.LIZ = c0m6u;
    }
}
