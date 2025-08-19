package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepicker;

import X.AbstractC1443570nYm;
import X.AnonymousClass0701;
import X.C07F3;
import X.C07JV;
import X.C1264104qK;
import X.C1295704vQ;
import X.C1608130rqC;
import X.InterfaceC1162704Zy;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import Y.ASListenerS21S0100000_32;
import android.app.Activity;
import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.utils.LikeEggHelper;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS151S0400000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LikeEggImagePickerDialog extends DialogFragment {
    public static final Companion Companion = new Companion();
    public Function0<Unit> cancelAction;
    public CompositeDisposable cd = new CompositeDisposable();
    public DataCenter dataCenter;
    public View dialogRoot;
    public boolean isImageLoading;
    public Function1<? super String, Unit> mClickAction;
    public View mCloseBtn;
    public RecyclerView mImageRecyclerView;
    public C1264104qK mImagesAdapter;
    public RecyclerView.OnScrollListener mOnScrollListener;
    public ImagePickViewModel mViewModel;

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        ImagePickViewModel imagePickViewModel = this.mViewModel;
        if (imagePickViewModel != null) {
            imagePickViewModel.Zk1(false);
        }
    }

    public final void initViewParams() {
        View view = this.dialogRoot;
        if (view != null) {
            TokenCert tokenCert = LikeEggHelper.LIZ;
            LayoutParamExtensionsKt.LJIIJ(view, LikeEggHelper.LIZ(this.dataCenter));
        }
        if (PadConfigUtils.LIZJ()) {
            View view2 = this.dialogRoot;
            if (view2 != null) {
                LayoutParamExtensionsKt.LJIILJJIL(UtilityKotlinExtentionsKt.LJIIJ(20), view2);
            }
            View view3 = this.dialogRoot;
            if (view3 != null) {
                LayoutParamExtensionsKt.LJIILIIL(view3, UtilityKotlinExtentionsKt.LJIIJ(20) - 2);
            }
            View view4 = this.dialogRoot;
            if (view4 != null) {
                LayoutParamExtensionsKt.LJIIJJI(view4, UtilityKotlinExtentionsKt.LJIIJ(20));
            }
            View view5 = this.dialogRoot;
            if (view5 != null) {
                LayoutParamExtensionsKt.LJIILL(view5, UtilityKotlinExtentionsKt.LJIIJ(375));
            }
        }
    }

    private final void initImageRecyclerView() {
        MutableLiveData<ArrayList<String>> mutableLiveData;
        RecyclerView recyclerView;
        C1264104qK c1264104qK = new C1264104qK();
        c1264104qK.b = new ALambdaS969S0100000_32(this, 95);
        this.mImagesAdapter = c1264104qK;
        RecyclerView recyclerView2 = this.mImageRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new GridLayoutManager(getContext(), 4));
        }
        RecyclerView recyclerView3 = this.mImageRecyclerView;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
        }
        RecyclerView recyclerView4 = this.mImageRecyclerView;
        if (recyclerView4 != null) {
            final int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(2);
            final int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(2);
            recyclerView4.addItemDecoration(new RecyclerView.ItemDecoration(iLJIIJ, iLJIIJ2) { // from class: X.05UQ
                public final int a;
                public final int b;
                public final int c = 4;

                {
                    this.a = iLJIIJ;
                    this.b = iLJIIJ2;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    int i = this.c;
                    int i2 = childAdapterPosition / i;
                    int i3 = childAdapterPosition % i;
                    int i4 = this.a;
                    outRect.left = (i3 * i4) / i;
                    outRect.right = i4 - (((i3 + 1) * i4) / i);
                    if (i2 >= 1) {
                        outRect.top = this.b;
                    }
                }
            });
        }
        C1264104qK c1264104qK2 = this.mImagesAdapter;
        if (c1264104qK2 != null) {
            c1264104qK2.a.clear();
            ImagePickViewModel imagePickViewModel = this.mViewModel;
            if (imagePickViewModel != null) {
                Collection<? extends String> collectionNCopies = imagePickViewModel.b;
                imagePickViewModel.b = null;
                if (collectionNCopies == null) {
                    collectionNCopies = Collections.nCopies(50, "");
                    Intrinsics.checkNotNullExpressionValue(collectionNCopies, "nCopies(...)");
                }
                c1264104qK2.a.addAll(collectionNCopies);
            }
            RecyclerView recyclerView5 = this.mImageRecyclerView;
            if (recyclerView5 != null) {
                recyclerView5.setAdapter(c1264104qK2);
            }
        }
        RecyclerView.OnScrollListener onScrollListener = this.mOnScrollListener;
        if (onScrollListener != null && (recyclerView = this.mImageRecyclerView) != null) {
            recyclerView.removeOnScrollListener(onScrollListener);
        }
        ASListenerS21S0100000_32 aSListenerS21S0100000_32 = new ASListenerS21S0100000_32(this, 2);
        this.mOnScrollListener = aSListenerS21S0100000_32;
        RecyclerView recyclerView6 = this.mImageRecyclerView;
        if (recyclerView6 != null) {
            recyclerView6.addOnScrollListener(aSListenerS21S0100000_32);
        }
        ImagePickViewModel imagePickViewModel2 = this.mViewModel;
        if (imagePickViewModel2 != null && (mutableLiveData = imagePickViewModel2.a) != null) {
            mutableLiveData.observe(this, new AObjectS169S0100000_32(this, 61));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -1);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C07F3.LIZLLL().LJFF();
        this.cd.dispose();
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        ImagePickViewModel imagePickViewModel;
        super.onViewStateRestored(bundle);
        if (bundle != null && (imagePickViewModel = this.mViewModel) != null) {
            imagePickViewModel.c = bundle.getInt("page_index", 0);
            imagePickViewModel.b = bundle.getStringArrayList("image_paths");
        }
    }

    private final void initViewVariable(View view) {
        this.mImageRecyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kso);
        this.mCloseBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close);
        this.dialogRoot = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dialog_root);
        View view2 = this.mCloseBtn;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 778));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        ArrayList<String> arrayList;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        ImagePickViewModel imagePickViewModel = this.mViewModel;
        if (imagePickViewModel != null) {
            C1264104qK c1264104qK = this.mImagesAdapter;
            if (c1264104qK != null && (arrayList = c1264104qK.a) != null) {
                outState.putStringArrayList("image_paths", arrayList);
            }
            outState.putInt("page_index", imagePickViewModel.c);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ContentResolver contentResolver;
        super.onCreate(bundle);
        if (PadConfigUtils.LIZJ()) {
            setStyle(1, R.style.__res_0x7f120bf8);
        } else {
            setStyle(1, R.style.__res_0x7f120bf7);
        }
        this.mViewModel = (ImagePickViewModel) ViewModelProviders.of(this).get(ImagePickViewModel.class);
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        if (activityLIZ != null && (contentResolver = activityLIZ.getContentResolver()) != null) {
            ImagePickViewModel imagePickViewModel = this.mViewModel;
            if (imagePickViewModel != null) {
                imagePickViewModel.d = contentResolver;
                return;
            }
            return;
        }
        ALogger.e("LikeEggImagePickerDialog", "contentResolver is null");
        dismiss();
    }

    public final void updateImages(ArrayList<String> arrayList) {
        ArrayList<String> arrayList2;
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        ArrayList<String> arrayList5;
        if (arrayList.isEmpty()) {
            return;
        }
        ImagePickViewModel imagePickViewModel = this.mViewModel;
        int size = 0;
        if (imagePickViewModel != null && imagePickViewModel.c == 0) {
            C1264104qK c1264104qK = this.mImagesAdapter;
            if (c1264104qK != null && (arrayList5 = c1264104qK.a) != null) {
                arrayList5.clear();
            }
            C1264104qK c1264104qK2 = this.mImagesAdapter;
            if (c1264104qK2 != null && (arrayList4 = c1264104qK2.a) != null) {
                arrayList4.addAll(arrayList);
            }
            C1264104qK c1264104qK3 = this.mImagesAdapter;
            if (c1264104qK3 != null) {
                c1264104qK3.notifyDataSetChanged();
                return;
            }
            return;
        }
        C1264104qK c1264104qK4 = this.mImagesAdapter;
        if (c1264104qK4 != null && (arrayList3 = c1264104qK4.a) != null) {
            size = arrayList3.size();
        }
        C1264104qK c1264104qK5 = this.mImagesAdapter;
        if (c1264104qK5 != null && (arrayList2 = c1264104qK5.a) != null) {
            arrayList2.addAll(arrayList);
        }
        C1264104qK c1264104qK6 = this.mImagesAdapter;
        if (c1264104qK6 == null) {
            return;
        }
        c1264104qK6.notifyItemRangeInserted(size, arrayList.size());
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        C07F3.LIZLLL().LIZ();
        super.show(manager, str);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        C07F3.LIZLLL().LIZ();
        super.showNow(manager, str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C07JV c07jvLJIJI;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII;
        Observable<AbstractC1443570nYm<PadOrientation>> observableOnValueChanged;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViewVariable(view);
        initViewParams();
        initImageRecyclerView();
        if (PadConfigUtils.LIZJ() && (c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null)) != null && (interfaceC1162704ZyLJII = c07jvLJIJI.LJII()) != null && (observableOnValueChanged = interfaceC1162704ZyLJII.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE), 384))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
        }
        C1608130rqC.LIZIZ("livesdk_vs_photo_album_show", new LinkedHashMap());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (PadConfigUtils.LIZJ()) {
            i = R.layout.__res_0x7f0d3ef1;
        } else {
            i = R.layout.__res_0x7f0d3ef0;
        }
        return inflater.inflate(i, viewGroup);
    }

    public static final class Companion {
        public static void LIZ(Context context, Function1 clickAction, Function0 cancelAction, DataCenter dataCenter) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(clickAction, "clickAction");
            Intrinsics.checkNotNullParameter(cancelAction, "cancelAction");
            ALogger.d("LikeEggImagePickerDialog", "start launch");
            TokenCert tokenCert = LikeEggHelper.LIZ;
            LikeEggHelper.LIZJ(new ALambdaS151S0400000_32(context, (Context) clickAction, (Function1<? super String, Unit>) cancelAction, (Function0<Unit>) dataCenter, (DataCenter) 5), AFLambdaS330S0000000_32.get$arr$(346));
        }
    }
}
