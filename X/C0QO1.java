package X;

import X.C0QO1;
import X.C429360Gln;
import X.InterfaceC673550QNi;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.CheckBox;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaState;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState;
import com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedConfig;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedMobEventHelper;
import com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.vesdk.VEUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0QO1, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QO1 implements InterfaceC672920QKx {
    public C1361905Eo LIZ;
    public C0QOB LIZIZ;
    public C0QO0 LIZLLL;
    public InterfaceC673550QNi LJ;
    public AVMediaChooseBaseFragment LJFF;
    public AVMediaChooseBaseFragment LJI;
    public AVMediaChooseBaseFragment LJII;
    public AVMediaChooseBaseFragment LJIIIIZZ;
    public int LJIIJJI;
    public String LJIIL;
    public ChooseMediaViewModel LJIILJJIL;
    public AvAlbumModel LJIILL;
    public MediaCheckHelper LJIILLIIL;
    public final ArrayList<MyMediaModel> LIZJ = new ArrayList<>();
    public Function0<? extends C0QRP> LJIIIZ = AFLambdaS314S0000000_16.get$arr$(NitaOptAB.OPEN_ALL);
    public int LJIIJ = 1;
    public List<String> LJIILIIL = new ArrayList();
    public int LJIIZILJ = R.string.__res_0x7f1162e1;

    @Override // X.InterfaceC672920QKx
    public final View LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIIIIZZ(ViewStub viewStub, Function0<Boolean> function0, Function0<Unit> function02, Function2<? super View, ? super Intent, Unit> function2, Function0<Unit> function03) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIIIZ(MyMediaModel media) {
        Intrinsics.checkNotNullParameter(media, "media");
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC672920QKx
    public final DuxCheckBox LJIILL() {
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final View LJIILLIIL() {
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIJJ(boolean z) {
    }

    @Override // X.InterfaceC672920QKx
    public final void LJJI(ECCommentModel eCCommentModel) {
    }

    @Override // X.InterfaceC672920QKx
    public final CheckBox getCheckBoxOrigin() {
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final void setVisibility(int i) {
    }

    @Override // X.InterfaceC672920QKx
    public final List<MyMediaModel> LJIIL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC672920QKx
    public final InterfaceC673550QNi LJIILJJIL() {
        return this.LJ;
    }

    @Override // X.InterfaceC672920QKx
    public final List<MyMediaModel> LJIIZILJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC672920QKx
    public final View LJI() {
        C1361905Eo c1361905Eo = this.LIZ;
        if (c1361905Eo == null) {
            return null;
        }
        return c1361905Eo;
    }

    @Override // X.InterfaceC672920QKx
    public final CutSameVideoImageExtraData LJII() {
        C0QOB c0qob = this.LIZIZ;
        if (c0qob == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            c0qob = null;
        }
        c0qob.getClass();
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final VideoImageMixedBaseAdapter LJIJ() {
        C0QOB c0qob = this.LIZIZ;
        if (c0qob == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            return null;
        }
        return c0qob;
    }

    @Override // X.InterfaceC672920QKx
    public final View getSureTextView() {
        C1361905Eo c1361905Eo = this.LIZ;
        if (c1361905Eo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            c1361905Eo = null;
        }
        return c1361905Eo.getSureTextView();
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIL() {
        C1361905Eo c1361905Eo = this.LIZ;
        C0QOB c0qob = null;
        if (c1361905Eo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            c1361905Eo = null;
        }
        C0QOB c0qob2 = this.LIZIZ;
        if (c0qob2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
        } else {
            c0qob = c0qob2;
        }
        c1361905Eo.LIZ(c0qob.getItemCount());
    }

    public final void LJJII() {
        Iterator<MyMediaModel> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        int i = 1;
        while (it.hasNext()) {
            it.next().b = i;
            i++;
        }
    }

    @Override // X.InterfaceC672920QKx
    public final View LJ() {
        C1361905Eo c1361905Eo = this.LIZ;
        if (c1361905Eo == null || this.LIZIZ == null) {
            return null;
        }
        RecyclerView mediaSelectRecyclerView = c1361905Eo.getMediaSelectRecyclerView();
        C0QOB c0qob = this.LIZIZ;
        if (c0qob == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            c0qob = null;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = mediaSelectRecyclerView.findViewHolderForAdapterPosition(c0qob.getItemCount());
        if (viewHolderFindViewHolderForAdapterPosition == null) {
            return null;
        }
        return viewHolderFindViewHolderForAdapterPosition.itemView;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII() {
        /*
            r6 = this;
            X.05Eo r0 = r6.LIZ
            if (r0 == 0) goto L34
            androidx.recyclerview.widget.RecyclerView r5 = r0.getMediaSelectRecyclerView()
            int r4 = r5.getChildCount()
            r3 = 0
        Ld:
            if (r3 >= r4) goto L34
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r5, r3)
            if (r0 == 0) goto L2f
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r5.getChildViewHolder(r0)
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter.VideoImageMixedBaseViewHolder
            if (r0 == 0) goto L2f
            com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter$VideoImageMixedBaseViewHolder r2 = (com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter.VideoImageMixedBaseViewHolder) r2
            if (r2 == 0) goto L2f
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r2.n
            if (r0 == 0) goto L32
            boolean r1 = r0.isLivePhotoType()
            r0 = 1
            if (r1 != r0) goto L32
        L2c:
            r2.k2(r0)
        L2f:
            int r3 = r3 + 1
            goto Ld
        L32:
            r0 = 0
            goto L2c
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QO1.LJJIII():void");
    }

    public final void LJJIFFI() {
        int i;
        String strRelease;
        boolean z;
        C1361905Eo c1361905Eo = this.LIZ;
        C1361905Eo c1361905Eo2 = null;
        if (c1361905Eo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            c1361905Eo = null;
        }
        View coreContainerView = c1361905Eo.getCoreContainerView();
        if (this.LIZJ.isEmpty()) {
            i = 8;
        } else {
            i = 0;
        }
        coreContainerView.setVisibility(i);
        C1361905Eo c1361905Eo3 = this.LIZ;
        if (c1361905Eo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            c1361905Eo3 = null;
        }
        DmtTextView sureTextView = c1361905Eo3.getSureTextView();
        int size = this.LIZJ.size();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sureTextView.getContext().getString(this.LJIIZILJ));
        if (size > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((char) 65288);
            sb2.append(size);
            sb2.append((char) 65289);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        sureTextView.setText(StringBuilderCache.release(sb));
        ChooseMediaViewModel chooseMediaViewModel = this.LJIILJJIL;
        if (chooseMediaViewModel != null) {
            String string = sureTextView.getText().toString();
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            chooseMediaViewModel.Jl1(0, string, z);
        }
        String str = this.LJIIL;
        if (str != null && str.length() != 0) {
            C1361905Eo c1361905Eo4 = this.LIZ;
            if (c1361905Eo4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                c1361905Eo4 = null;
            }
            c1361905Eo4.setHintText(this.LJIIL);
        }
        if (this.LIZJ.size() == 0) {
            C1361905Eo c1361905Eo5 = this.LIZ;
            if (c1361905Eo5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            } else {
                c1361905Eo2 = c1361905Eo5;
            }
            c1361905Eo2.getClass();
            C298490BgC.LIZ(c1361905Eo2.c, false, AFLambdaS314S0000000_16.get$arr$(125), AFLambdaS314S0000000_16.get$arr$(126), UIUtils.dip2Px(c1361905Eo2.getContext(), 80.0f));
            return;
        }
        C1361905Eo c1361905Eo6 = this.LIZ;
        if (c1361905Eo6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
        } else {
            c1361905Eo2 = c1361905Eo6;
        }
        c1361905Eo2.getClass();
        C298490BgC.LIZ(c1361905Eo2.c, true, AFLambdaS314S0000000_16.get$arr$(125), AFLambdaS314S0000000_16.get$arr$(126), UIUtils.dip2Px(c1361905Eo2.getContext(), 80.0f));
    }

    @Override // X.InterfaceC672920QKx
    public final boolean LIZIZ(MyMediaModel myMediaModel) {
        C0QOB c0qob = this.LIZIZ;
        if (c0qob == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            c0qob = null;
        }
        c0qob.getClass();
        return true;
    }

    @Override // X.InterfaceC672920QKx
    public final boolean LIZJ(MyMediaModel myMediaModel) {
        C0QOB c0qob = this.LIZIZ;
        if (c0qob == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            c0qob = null;
        }
        c0qob.getClass();
        return true;
    }

    @Override // X.InterfaceC672920QKx
    public final void LJFF(int i) {
        C1361905Eo c1361905Eo = this.LIZ;
        if (c1361905Eo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            c1361905Eo = null;
        }
        c1361905Eo.LIZ(i);
    }

    @Override // X.InterfaceC672920QKx
    public final View LJIJJLI(int i) {
        View viewFindViewByPosition;
        C1361905Eo c1361905Eo = this.LIZ;
        if (c1361905Eo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            c1361905Eo = null;
        }
        RecyclerView.LayoutManager layoutManager = c1361905Eo.getMediaSelectRecyclerView().getLayoutManager();
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(i)) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewByPosition, R.id.zd_);
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIJI(VideoImageMixedConfig videoImageMixedConfig) {
        AvAlbumModel avAlbumModel = videoImageMixedConfig.LJIIJ;
        if (avAlbumModel != null) {
            this.LJIILL = avAlbumModel;
            this.LJIIJ = avAlbumModel.L;
            this.LJIIJJI = avAlbumModel.M;
            this.LJIIL = avAlbumModel.p1;
            RangesKt___RangesKt.coerceAtLeast(avAlbumModel.P, avAlbumModel.N);
        }
        this.LIZLLL = videoImageMixedConfig.LIZ;
        this.LJ = videoImageMixedConfig.LIZIZ;
        this.LJFF = videoImageMixedConfig.LIZJ;
        this.LJI = videoImageMixedConfig.LIZLLL;
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment = videoImageMixedConfig.LJ;
        this.LJII = aVMediaChooseBaseFragment;
        this.LJIIIIZZ = videoImageMixedConfig.LJFF;
        if (aVMediaChooseBaseFragment != null) {
            aVMediaChooseBaseFragment.vV(true);
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment2 = this.LJIIIIZZ;
        if (aVMediaChooseBaseFragment2 != null) {
            aVMediaChooseBaseFragment2.vV(true);
        }
        C0QQO.LJ = "multi_select";
        this.LJIILIIL = videoImageMixedConfig.LJII;
        this.LJIILJJIL = videoImageMixedConfig.LJIIIZ;
        this.LJIILLIIL = videoImageMixedConfig.LJIIJJI;
        this.LJIIIZ = videoImageMixedConfig.LJIIL;
    }

    public final int LJJIIJZLJL(MyMediaModel myMediaModel) {
        if (myMediaModel == null) {
            return -1;
        }
        C0QOB c0qob = this.LIZIZ;
        if (c0qob == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            c0qob = null;
        }
        c0qob.LLLLLL(myMediaModel);
        if (this.LIZJ.contains(myMediaModel)) {
            if (myMediaModel.f != null) {
                r1.g--;
            } else {
                myMediaModel.g--;
            }
        }
        this.LIZJ.remove(myMediaModel);
        ChooseMediaViewModel chooseMediaViewModel = this.LJIILJJIL;
        if (chooseMediaViewModel != null) {
            chooseMediaViewModel.tl1(myMediaModel);
        }
        LJJII();
        LJJIFFI();
        int size = (this.LJIIJJI - this.LIZJ.size()) - this.LJIILIIL.size();
        if (size < 0) {
            return 0;
        }
        return size;
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIIJJI(final MyMediaModel myMediaModel) {
        if (myMediaModel != null) {
            if (myMediaModel.isVideoType() && myMediaModel.getDuration() < 1000) {
                CreativeStyleToastFactory.LIZJ(getSureTextView().getContext(), getSureTextView().getContext().getResources().getString(R.string.__res_0x7f11b560, 1L));
                return;
            }
            if (myMediaModel.isVideoType() && myMediaModel.getDuration() > 600000) {
                CreativeStyleToastFactory.LIZJ(getSureTextView().getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f112232));
                return;
            }
            MediaCheckHelper mediaCheckHelper = this.LJIILLIIL;
            if (mediaCheckHelper != null) {
                InterfaceC528970Ki4 interfaceC528970Ki4 = new InterfaceC528970Ki4() { // from class: X.0QNv
                    @Override // X.InterfaceC528970Ki4
                    public final void onFailure() {
                    }

                    @Override // X.InterfaceC528970Ki4
                    public final void LIZ(VEUtils.VEVideoFileInfo vEVideoFileInfo) {
                        InterfaceC673550QNi interfaceC673550QNi = this.LIZ.LJ;
                        if (interfaceC673550QNi != null) {
                            interfaceC673550QNi.LIZ("single", CollectionsKt__CollectionsKt.arrayListOf(myMediaModel));
                        }
                    }
                };
                if (myMediaModel.isVideoType()) {
                    mediaCheckHelper.LJFF(myMediaModel, interfaceC528970Ki4, null, null, null, true, true);
                    return;
                } else {
                    mediaCheckHelper.LIZJ(myMediaModel, interfaceC528970Ki4, true);
                    return;
                }
            }
            InterfaceC673550QNi interfaceC673550QNi = this.LJ;
            if (interfaceC673550QNi == null) {
                return;
            }
            interfaceC673550QNi.LIZ("single", CollectionsKt__CollectionsKt.arrayListOf(myMediaModel));
        }
    }

    @Override // X.InterfaceC672920QKx
    public final void LIZ(int i, int i2) {
        LJJIIJ(i, i2, true);
    }

    @Override // X.InterfaceC672920QKx
    public final int LJIILIIL(MyMediaModel myMediaModel, boolean z) {
        if (z) {
            if (myMediaModel != null) {
                if (!this.LIZJ.contains(myMediaModel)) {
                    MyMediaModel myMediaModel2 = myMediaModel.f;
                    if (myMediaModel2 != null) {
                        myMediaModel2.g++;
                    } else {
                        myMediaModel.g++;
                    }
                }
                this.LIZJ.add(myMediaModel);
                C0QOB c0qob = this.LIZIZ;
                C0QOB c0qob2 = null;
                if (c0qob == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                    c0qob = null;
                }
                c0qob.LLLLIL(myMediaModel);
                ChooseMediaViewModel chooseMediaViewModel = this.LJIILJJIL;
                if (chooseMediaViewModel != null) {
                    chooseMediaViewModel.sl1(myMediaModel);
                }
                LJJII();
                LJJIFFI();
                C1361905Eo c1361905Eo = this.LIZ;
                if (c1361905Eo == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    c1361905Eo = null;
                }
                C0QOB c0qob3 = this.LIZIZ;
                if (c0qob3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                } else {
                    c0qob2 = c0qob3;
                }
                c1361905Eo.LIZ(c0qob2.getItemCount());
                C0QQO.LJ(myMediaModel, AFLambdaS365S0000000_12.get$arr$(156));
                int size = (this.LJIIJJI - this.LIZJ.size()) - this.LJIILIIL.size();
                if (size < 0 || size == 0) {
                }
            }
            return this.LIZJ.size();
        }
        LJJIIJZLJL(myMediaModel);
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment = this.LJI;
        if (aVMediaChooseBaseFragment != null) {
            aVMediaChooseBaseFragment.GV();
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment2 = this.LJII;
        if (aVMediaChooseBaseFragment2 != null) {
            aVMediaChooseBaseFragment2.GV();
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment3 = this.LJIIIIZZ;
        if (aVMediaChooseBaseFragment3 != null) {
            aVMediaChooseBaseFragment3.GV();
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment4 = this.LJFF;
        if (aVMediaChooseBaseFragment4 != null) {
            aVMediaChooseBaseFragment4.GV();
        }
        C0QRP c0qrpInvoke = this.LJIIIZ.invoke();
        if (c0qrpInvoke != null) {
            c0qrpInvoke.SU0();
        }
        return this.LIZJ.size();
    }

    @Override // X.InterfaceC672920QKx
    public final void LJJ(Context context, LifecycleOwner lifecycleOwner, Function0 contentViewProvider) {
        ChooseMediaViewModel chooseMediaViewModel;
        MutableLiveData<C526060KdN> mutableLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentViewProvider, "contentViewProvider");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1361905Eo c1361905Eo = (C1361905Eo) contentViewProvider.invoke();
        if (c1361905Eo == null) {
            return;
        }
        this.LIZ = c1361905Eo;
        this.LIZIZ = new C0QOB();
        C1361905Eo c1361905Eo2 = this.LIZ;
        C1361905Eo c1361905Eo3 = null;
        if (c1361905Eo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            c1361905Eo2 = null;
        }
        RecyclerView mediaSelectRecyclerView = c1361905Eo2.getMediaSelectRecyclerView();
        C0QOB c0qob = this.LIZIZ;
        if (c0qob == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            c0qob = null;
        }
        mediaSelectRecyclerView.setAdapter(c0qob);
        LJJIFFI();
        C429380Glp.LIZ.getClass();
        Task.callInBackground(CallableC429370Glo.a);
        C0QOB c0qob2 = this.LIZIZ;
        if (c0qob2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            c0qob2 = null;
        }
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new C0QWX(c0qob2));
        C1361905Eo c1361905Eo4 = this.LIZ;
        if (c1361905Eo4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            c1361905Eo4 = null;
        }
        itemTouchHelper.attachToRecyclerView(c1361905Eo4.getMediaSelectRecyclerView());
        ChooseMediaViewModel chooseMediaViewModel2 = this.LJIILJJIL;
        if (chooseMediaViewModel2 != null) {
            chooseMediaViewModel2.Bl1(this.LJIIJ, this.LJIIJJI, null, false);
        }
        C0QOB c0qob3 = this.LIZIZ;
        if (c0qob3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            c0qob3 = null;
        }
        c0qob3.c = new C0QO0() { // from class: X.0QNz
            @Override // X.C0QO0
            public final void LIZJ(MyMediaModel myMediaModel) {
                ShortVideoContext shortVideoContext;
                if (myMediaModel == null) {
                    return;
                }
                Iterator<MyMediaModel> it = this.LIZ.LIZJ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                int i = 1;
                while (it.hasNext()) {
                    MyMediaModel next = it.next();
                    if (Intrinsics.areEqual(myMediaModel.getFileLocalUriPath(), next.getFileLocalUriPath()) && TextUtils.equals(myMediaModel.LIZIZ(), next.LIZIZ())) {
                        next.b = -1;
                    } else {
                        next.b = i;
                        i++;
                    }
                }
                this.LIZ.LJJIIJZLJL(myMediaModel);
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment = this.LIZ.LJFF;
                if (aVMediaChooseBaseFragment != null) {
                    aVMediaChooseBaseFragment.VV(myMediaModel);
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment2 = this.LIZ.LJI;
                if (aVMediaChooseBaseFragment2 != null) {
                    aVMediaChooseBaseFragment2.VV(myMediaModel);
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment3 = this.LIZ.LJII;
                if (aVMediaChooseBaseFragment3 != null) {
                    aVMediaChooseBaseFragment3.VV(myMediaModel);
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment4 = this.LIZ.LJIIIIZZ;
                if (aVMediaChooseBaseFragment4 != null) {
                    aVMediaChooseBaseFragment4.VV(myMediaModel);
                }
                C0QRP c0qrpInvoke = this.LIZ.LJIIIZ.invoke();
                int i2 = 0;
                if (c0qrpInvoke != null) {
                    c0qrpInvoke.aq0(myMediaModel, false);
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment5 = this.LIZ.LJFF;
                if (aVMediaChooseBaseFragment5 != null) {
                    aVMediaChooseBaseFragment5.GV();
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment6 = this.LIZ.LJI;
                if (aVMediaChooseBaseFragment6 != null) {
                    aVMediaChooseBaseFragment6.GV();
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment7 = this.LIZ.LJII;
                if (aVMediaChooseBaseFragment7 != null) {
                    aVMediaChooseBaseFragment7.GV();
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment8 = this.LIZ.LJIIIIZZ;
                if (aVMediaChooseBaseFragment8 != null) {
                    aVMediaChooseBaseFragment8.GV();
                }
                C0QRP c0qrpInvoke2 = this.LIZ.LJIIIZ.invoke();
                if (c0qrpInvoke2 != null) {
                    c0qrpInvoke2.SU0();
                }
                C0QO0 c0qo0 = this.LIZ.LIZLLL;
                if (c0qo0 != null) {
                    c0qo0.LIZJ(myMediaModel);
                }
                myMediaModel.isVideoType();
                VideoImageMixedMobEventHelper.LIZIZ(Boolean.FALSE, "click_delete", this.LIZ.LJIILL);
                C0QO1 c0qo1 = this.LIZ;
                AvAlbumModel avAlbumModel = c0qo1.LJIILL;
                if (avAlbumModel != null && avAlbumModel.a == 39) {
                    ArrayList<MyMediaModel> arrayList = c0qo1.LIZJ;
                    if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                        Iterator<MyMediaModel> it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            if ((!it2.next().isVideoType()) && (i2 = i2 + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    AvAlbumModel avAlbumModel2 = this.LIZ.LJIILL;
                    if (avAlbumModel2 != null) {
                        shortVideoContext = avAlbumModel2.b;
                    } else {
                        shortVideoContext = null;
                    }
                    VideoImageMixedMobEventHelper.LIZJ(shortVideoContext, i2);
                }
            }

            @Override // X.C0QO0
            public final void LIZ(int i, int i2) {
                this.LIZ.LJJIIJ(i, i2, false);
            }

            @Override // X.C0QO0
            public final void LIZIZ(MyMediaModel myMediaModel, View view) {
                C0QO0 c0qo0 = this.LIZ.LIZLLL;
                if (c0qo0 != null) {
                    c0qo0.LIZIZ(myMediaModel, view);
                }
                if (myMediaModel != null) {
                    CreativeMonitorExperiment.LJII("edit_clip_preview", new ALambdaS26S0010000_16(myMediaModel.isVideoType(), 12));
                }
            }
        };
        C1361905Eo c1361905Eo5 = this.LIZ;
        if (c1361905Eo5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            c1361905Eo5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1361905Eo5.getSureTextView(), new AbstractViewOnClickListenerC1395280mIt() { // from class: com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedBottomTabController$init$2
            {
                super(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 2);
            }

            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                ArrayList<MyMediaModel> arrayList = this.f.LIZJ;
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator<MyMediaModel> it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (C429360Gln.LIZLLL(it.next())) {
                            C0QO1 c0qo1 = this.f;
                            InterfaceC673550QNi interfaceC673550QNi = c0qo1.LJ;
                            if (interfaceC673550QNi != null) {
                                interfaceC673550QNi.LIZLLL(c0qo1.LIZJ);
                            }
                            if (this.f.LIZJ.size() > 1) {
                                CreativeMonitorExperiment.LJII("multi_import_video_error", AFLambdaS371S0000000_16.get$arr$(69));
                                return;
                            }
                            return;
                        }
                    }
                }
                C0QO1 c0qo12 = this.f;
                InterfaceC673550QNi interfaceC673550QNi2 = c0qo12.LJ;
                if (interfaceC673550QNi2 != null) {
                    interfaceC673550QNi2.LIZLLL(c0qo12.LIZJ);
                }
            }
        });
        C1361905Eo c1361905Eo6 = this.LIZ;
        if (c1361905Eo6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
        } else {
            c1361905Eo3 = c1361905Eo6;
        }
        C05U6.LIZ(c1361905Eo3.getSureTextView());
        ChooseMediaViewModel chooseMediaViewModel3 = this.LJIILJJIL;
        if (chooseMediaViewModel3 != null && (mutableLiveData = chooseMediaViewModel3.n) != null) {
            mutableLiveData.observe(lifecycleOwner, new C507570Joe(new ALambdaS900S0100000_16(this, 170)));
        }
        if (AlbumChangeLivePhotoState.LIZ() && (chooseMediaViewModel = this.LJIILJJIL) != null) {
            chooseMediaViewModel.Zk1(lifecycleOwner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedBottomTabController$init$4
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getChangeLivePhotoState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 171));
        }
    }

    public final void LJJIIJ(int i, int i2, boolean z) {
        boolean z2;
        String str;
        boolean z3 = true;
        if (i >= 0 && i < this.LIZJ.size()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i2 < 0 || i2 >= this.LIZJ.size()) {
            z3 = false;
        }
        if (z2 && z3) {
            MyMediaModel myMediaModelRemove = this.LIZJ.remove(i);
            Intrinsics.checkNotNullExpressionValue(myMediaModelRemove, "removeAt(...)");
            MyMediaModel myMediaModel = myMediaModelRemove;
            this.LIZJ.add(i2, myMediaModel);
            LJJII();
            AVMediaChooseBaseFragment aVMediaChooseBaseFragment = this.LJFF;
            if (aVMediaChooseBaseFragment != null) {
                aVMediaChooseBaseFragment.IV();
            }
            AVMediaChooseBaseFragment aVMediaChooseBaseFragment2 = this.LJII;
            if (aVMediaChooseBaseFragment2 != null) {
                aVMediaChooseBaseFragment2.IV();
            }
            AVMediaChooseBaseFragment aVMediaChooseBaseFragment3 = this.LJIIIIZZ;
            if (aVMediaChooseBaseFragment3 != null) {
                aVMediaChooseBaseFragment3.IV();
            }
            AVMediaChooseBaseFragment aVMediaChooseBaseFragment4 = this.LJI;
            if (aVMediaChooseBaseFragment4 != null) {
                aVMediaChooseBaseFragment4.IV();
            }
            C0QRP c0qrpInvoke = this.LJIIIZ.invoke();
            if (c0qrpInvoke != null) {
                c0qrpInvoke.NA0();
            }
            C0QO0 c0qo0 = this.LIZLLL;
            if (c0qo0 != null) {
                c0qo0.LIZ(i, i2);
            }
            CreativeMonitorExperiment.LJII("edit_clips_order", new ALambdaS26S0010000_16(myMediaModel.isVideoType(), 9));
            AvAlbumModel avAlbumModel = this.LJIILL;
            if (avAlbumModel != null && (str = avAlbumModel.i) != null) {
                if (EnableTarotV2.LIZ()) {
                    TarotV2 tarotV2LIZLLL = C0QZ8.LIZLLL(str);
                    if (tarotV2LIZLLL != null) {
                        ((C1880650yvk) tarotV2LIZLLL.LJIIIIZZ.getValue()).LJFF(i, i2);
                    }
                } else {
                    Tarot tarotLIZLLL = C676230QXq.LIZLLL(str);
                    if (tarotLIZLLL != null) {
                        ((C1880650yvk) tarotLIZLLL.LJII.getValue()).LJFF(i, i2);
                    }
                }
            }
        }
        if (z) {
            C0QOB c0qob = this.LIZIZ;
            if (c0qob == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                c0qob = null;
            }
            c0qob.LLLLLZIL(i, i2);
        }
    }
}
