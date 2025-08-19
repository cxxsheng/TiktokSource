package com.bytedance.android.gamecp.business.imagechoose;

import X.C0WPV;
import X.C0WW9;
import X.C0WWD;
import X.C0WWE;
import X.C1478570oTE;
import X.C1484260ocP;
import X.C674610QRk;
import X.C826900WPd;
import X.C827220WQj;
import X.C828180WUb;
import X.C828200WUd;
import X.C834190WhC;
import X.InterfaceC832290We8;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS107S0100000_20;
import Y.AOSubscribeS769S0100000_20;
import Y.ASListenerS11S0100000_20;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2;
import com.bytedance.android.gamecp.business.imagechoose.ImageChooseDialog;
import com.bytedance.android.gamecp.common.ui.LiveLoadingDialog;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.photoviewer.photoviewer.PVMediaModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class ImageChooseDialog extends BaseGamePromoteDialogV2 {
    public static final C0WWD Companion = new Object() { // from class: X.0WWD
    };
    public int currentPosition;
    public ConstraintLayout imageViewer;
    public C828180WUb mImageChooseAdapter;
    public C827220WQj mImageChooseSummaryAdapter;
    public View mImageSummaryView;
    public final ArrayList<C828200WUd> mInputMediaModels;
    public volatile boolean mIsLoading;
    public ImageView mIvCancel;
    public LiveLoadingDialog mLiveLoadingDialog;
    public boolean mLiveLoadingDialogShow;
    public final int mMaxSelectNum;
    public final ArrayList<C828200WUd> mMediaModels;
    public volatile boolean mNoMore;
    public int mPageCount;
    public final int mPageSize;
    public RecyclerView mRvImages;
    public RecyclerView mRvImagesSummary;
    public RecyclerView mRvImagesViewer;
    public LinkedList<C828200WUd> mSelectMediaModels;
    public TextView mTvConfirm;
    public TextView mTvSummaryTip;
    public final boolean mUploadAfterSelected;
    public final Function1<LinkedList<C828200WUd>, Unit> onImageChooseListener;
    public final Function1<C828200WUd, Unit> onImageSummaryCancelListener;
    public final Function1<ArrayList<C828200WUd>, Unit> onResult;
    public final JSONObject params;
    public final Integer specifyPortraitWidth;

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int getLayoutId() {
        return R.layout.__res_0x7f0d1413;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public Integer getBackgroundId() {
        return Integer.valueOf(R.drawable.__res_0x7f0858de);
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int[] initDialogSize() {
        return new int[]{-1, -1, -1, -1};
    }

    private final void loadData() {
        getMCompositeDisposable().add(Observable.create(new AOSubscribeS769S0100000_20(this, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 25), 3)));
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_imagechoose_ImageChooseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Disposable disposableSubscribe = C1478570oTE.LIZ().LIZJ(C0WPV.class).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 28), 3));
        if (disposableSubscribe != null) {
            getMCompositeDisposable().add(disposableSubscribe);
        }
    }

    private final void updateText() {
        TextView textView;
        TextView textView2;
        JSONObject jSONObject = this.params;
        if (jSONObject == null) {
            return;
        }
        try {
            String string = JSONObjectProtectorUtils.getString(jSONObject, "bottom_view_title");
            Intrinsics.checkNotNull(string);
            if (string.length() > 0 && (textView2 = this.mTvSummaryTip) != null) {
                textView2.setText(string);
            }
            String string2 = JSONObjectProtectorUtils.getString(this.params, "next_button_text");
            Intrinsics.checkNotNull(string2);
            if (string2.length() > 0 && (textView = this.mTvConfirm) != null) {
                textView.setText(string2);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.ima12.ima13", "ute", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initView() {
        SimpleItemAnimator simpleItemAnimator;
        String string;
        String str = "";
        this.mRvImages = (RecyclerView) findViewById(R.id.wnz);
        this.mIvCancel = (ImageView) findViewById(R.id.mou);
        this.mTvConfirm = (TextView) findViewById(R.id.tv_confirm);
        this.mRvImagesSummary = (RecyclerView) findViewById(R.id.wob);
        this.mImageSummaryView = findViewById(R.id.lik);
        this.mTvSummaryTip = (TextView) findViewById(R.id._29q_res_0x7f0abdae);
        this.imageViewer = (ConstraintLayout) findViewById(R.id.dpq);
        View viewFindViewById = findViewById(R.id.mo0);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 109));
        }
        TextView textView = this.mTvSummaryTip;
        if (textView != null) {
            textView.setText(C826900WPd.LJIIJJI(R.string.__res_0x7f1198ee, Integer.valueOf(this.mMaxSelectNum)));
        }
        TextView textView2 = this.mTvConfirm;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS57S0100000_20(this, 21));
        }
        ImageView imageView = this.mIvCancel;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 110));
        }
        updateText();
        RecyclerView recyclerView = this.mRvImages;
        RecyclerView.ItemAnimator itemAnimator = null;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(null, 4));
        }
        RecyclerView recyclerView2 = this.mRvImages;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new C674610QRk(4, UtilityKotlinExtentionsKt.LIZJ(2)));
        }
        RecyclerView recyclerView3 = this.mRvImages;
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener(new ASListenerS11S0100000_20(this, 0));
        }
        RecyclerView recyclerView4 = this.mRvImages;
        if (recyclerView4 != null) {
            recyclerView4.setItemViewCacheSize(8);
        }
        try {
            JSONObject jSONObject = this.params;
            if (jSONObject != null && (string = JSONObjectProtectorUtils.getString(jSONObject, "limit_tips")) != null) {
                str = string;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.ima12.ima13", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C828180WUb c828180WUb = new C828180WUb(getMContext(), this.mMaxSelectNum, this.mInputMediaModels, this.specifyPortraitWidth, str, new ALambdaS904S0100000_20(this, 24));
        this.mImageChooseAdapter = c828180WUb;
        RecyclerView recyclerView5 = this.mRvImages;
        if (recyclerView5 != null) {
            recyclerView5.setAdapter(c828180WUb);
        }
        RecyclerView recyclerView6 = this.mRvImages;
        if (recyclerView6 != null) {
            itemAnimator = recyclerView6.getItemAnimator();
        }
        if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        C828180WUb c828180WUb2 = this.mImageChooseAdapter;
        if (c828180WUb2 != null) {
            Function1<LinkedList<C828200WUd>, Unit> function1 = this.onImageChooseListener;
            Intrinsics.checkNotNullParameter(function1, "<set-?>");
            c828180WUb2.o = function1;
        }
        RecyclerView recyclerView7 = this.mRvImagesSummary;
        if (recyclerView7 != null) {
            recyclerView7.setLayoutManager(new LinearLayoutManager(getMContext(), 0, false));
        }
        C827220WQj c827220WQj = new C827220WQj(getMContext());
        this.mImageChooseSummaryAdapter = c827220WQj;
        RecyclerView recyclerView8 = this.mRvImagesSummary;
        if (recyclerView8 != null) {
            recyclerView8.setAdapter(c827220WQj);
        }
        RecyclerView recyclerView9 = this.mRvImagesSummary;
        if (recyclerView9 != null) {
            final int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(16);
            recyclerView9.addItemDecoration(new RecyclerView.ItemDecoration(iLIZJ) { // from class: X.0WWB
                public final int a;
                public final int b = 0;

                {
                    this.a = iLIZJ;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView10, RecyclerView.State state) {
                    int childPosition = recyclerView10.getChildPosition(view);
                    int i = this.b;
                    if (i == 0) {
                        if (childPosition != 0) {
                            rect.left = this.a;
                        }
                    } else {
                        if (1 != i) {
                            return;
                        }
                        rect.top = this.a;
                    }
                }
            });
        }
        C827220WQj c827220WQj2 = this.mImageChooseSummaryAdapter;
        if (c827220WQj2 != null) {
            Function1<C828200WUd, Unit> function12 = this.onImageSummaryCancelListener;
            Intrinsics.checkNotNullParameter(function12, "<set-?>");
            c827220WQj2.d = function12;
        }
        loadData();
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_imagechoose_ImageChooseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(baseGamePromoteDialogV2);
        }
        super.onStart();
    }

    public final void loadMore(final int i) {
        getMCompositeDisposable().add(Observable.create(new ObservableOnSubscribe() { // from class: X.0WWC
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<C828200WUd>> subscriber) {
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                this.LIZ.mIsLoading = true;
                ImageChooseDialog imageChooseDialog = this.LIZ;
                List<C828200WUd> images = imageChooseDialog.getImages(imageChooseDialog.getMContext(), false, this.LIZ.mPageSize, i, null);
                int size = images.size();
                ImageChooseDialog imageChooseDialog2 = this.LIZ;
                if (size < imageChooseDialog2.mPageSize) {
                    imageChooseDialog2.mNoMore = true;
                }
                this.LIZ.mMediaModels.addAll(images);
                subscriber.onNext(images);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 26), 3)));
    }

    public final void openImageViewer(int i) {
        Drawable background;
        this.currentPosition = i;
        this.mRvImagesViewer = (RecyclerView) findViewById(R.id.wn__res_0x7f0a945c);
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getMContext());
        RecyclerView recyclerView = this.mRvImagesViewer;
        if (recyclerView != null) {
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        try {
            new PagerSnapHelper().attachToRecyclerView(this.mRvImagesViewer);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.ima12.ima13", "opimvie16", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        final TextView textView = (TextView) findViewById(R.id._2gt_res_0x7f0ab91a);
        if (this.mMediaModels.get(i).c) {
            if (textView != null) {
                textView.setText(String.valueOf(this.mMediaModels.get(i).d));
                textView.setBackgroundResource(R.drawable.__res_0x7f08220b);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(this, textView, 37));
            }
        } else if (textView != null) {
            textView.setBackgroundResource(R.drawable.__res_0x7f08220d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(this, textView, 37));
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C828200WUd> it = this.mMediaModels.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C828200WUd next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String strRelease = next.f;
            if (strRelease == null || !StringsKt__StringsJVMKt.startsWith$default(strRelease, "file://", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(strRelease);
                strRelease = StringBuilderCache.release(sb);
            }
            arrayList.add(new PVMediaModel(Uri.parse(strRelease).getPath(), 1));
        }
        C834190WhC c834190WhC = new C834190WhC(getMContext(), arrayList, new ALambdaS851S0100000_20(this, 16));
        RecyclerView recyclerView2 = this.mRvImagesViewer;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.05NW
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView3, int i2) {
                    int iFindFirstCompletelyVisibleItemPosition;
                    Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                    super.onScrollStateChanged(recyclerView3, i2);
                    if (i2 != 0 || (iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition()) == -1) {
                        return;
                    }
                    ImageChooseDialog imageChooseDialog = this;
                    imageChooseDialog.currentPosition = iFindFirstCompletelyVisibleItemPosition;
                    if (imageChooseDialog.mMediaModels.get(iFindFirstCompletelyVisibleItemPosition).c) {
                        TextView textView2 = textView;
                        if (textView2 != null) {
                            ImageChooseDialog imageChooseDialog2 = this;
                            textView2.setText(String.valueOf(imageChooseDialog2.mMediaModels.get(imageChooseDialog2.currentPosition).d));
                        }
                        TextView textView3 = textView;
                        if (textView3 != null) {
                            textView3.setBackgroundResource(R.drawable.__res_0x7f08220b);
                            return;
                        }
                        return;
                    }
                    TextView textView4 = textView;
                    if (textView4 != null) {
                        textView4.setText("");
                    }
                    TextView textView5 = textView;
                    if (textView5 == null) {
                        return;
                    }
                    textView5.setBackgroundResource(R.drawable.__res_0x7f08220d);
                }
            });
        }
        RecyclerView recyclerView3 = this.mRvImagesViewer;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(c834190WhC);
        }
        c834190WhC.c = new InterfaceC832290We8() { // from class: X.0WWA
            @Override // X.InterfaceC832290We8
            public final void onTransitionBegin(int i2) {
            }

            @Override // X.InterfaceC832290We8
            public final void onTransitionEnd(int i2) {
                ConstraintLayout constraintLayout;
                if (i2 == 2 && (constraintLayout = this.LIZ.imageViewer) != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(constraintLayout);
                }
            }

            @Override // X.InterfaceC832290We8
            public final void onTransitionChanged(int i2, float f) {
                Drawable background2;
                ConstraintLayout constraintLayout = this.LIZ.imageViewer;
                if (constraintLayout != null && (background2 = constraintLayout.getBackground()) != null) {
                    background2.setAlpha((int) (f * 255));
                }
            }
        };
        c834190WhC.notifyDataSetChanged();
        ConstraintLayout constraintLayout = this.imageViewer;
        if (constraintLayout != null && (background = constraintLayout.getBackground()) != null) {
            background.setAlpha(255);
        }
        ConstraintLayout constraintLayout2 = this.imageViewer;
        if (constraintLayout2 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(constraintLayout2);
        }
        RecyclerView recyclerView4 = this.mRvImagesViewer;
        if (recyclerView4 != null) {
            recyclerView4.scrollToPosition(i);
        }
    }

    public final String appendSelection(String str, String toBeAppend) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(toBeAppend, "toBeAppend");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" AND ");
            sb2.append(toBeAppend);
            toBeAppend = StringBuilderCache.release(sb2);
        }
        sb.append(toBeAppend);
        return StringBuilderCache.release(sb);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent event) {
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(event, "event");
        if (i == 4 && (constraintLayout = this.imageViewer) != null && constraintLayout.getVisibility() == 0) {
            ConstraintLayout constraintLayout2 = this.imageViewer;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(8);
            }
            return true;
        }
        return super.onKeyDown(i, event);
    }

    private final C0WW9 getQuerySelectionParams(C0WWE c0wwe, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("date_modified ");
        sb.append("DESC");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" LIMIT ");
        sb2.append(i2);
        sb2.append(" OFFSET ");
        sb2.append(i * i2);
        String strRelease2 = StringBuilderCache.release(sb2);
        ArrayList arrayList = new ArrayList();
        String str = null;
        if (!TextUtils.isEmpty(null)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('%');
            sb3.append((String) null);
            sb3.append('%');
            arrayList.add(StringBuilderCache.release(sb3));
            str = "_data like ?";
        }
        C0WW9 c0ww9 = new C0WW9();
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        c0ww9.LIZ = strRelease;
        Intrinsics.checkNotNullParameter(strRelease2, "<set-?>");
        c0ww9.LIZIZ = strRelease2;
        c0ww9.LIZJ = str;
        c0ww9.LIZLLL = arrayList;
        return c0ww9;
    }

    private final List<C828200WUd> getImagesForLocalPath(Context context, String str, String[] strArr, String str2) {
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = {"_id", "_data", "date_modified", "mime_type", "_size", "latitude", "longitude", "_data", "date_modified", "orientation", "width", "height", "datetaken"};
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr2, str, strArr, "_id DESC");
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.ima12.ima13", "gimafolocpat", "java/lang/Throwable", ProfileManager.VERSION);
                C1484260ocP.LIZJ("Error", th, false);
            } finally {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                }
            }
        }
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
            return arrayList;
        }
        while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
            long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(0);
            String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(1);
            long j2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(2);
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(3);
            long j3 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(4);
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getDouble(5);
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getDouble(6);
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(7);
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(8);
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(9);
            int i = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(10);
            int i2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(11);
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(12);
            if (j3 > 0) {
                C828200WUd c828200WUd = new C828200WUd(j);
                c828200WUd.f = string;
                c828200WUd.h = j2;
                c828200WUd.i = i;
                c828200WUd.j = i2;
                arrayList.add(c828200WUd);
            }
        }
        return arrayList;
    }

    public final List<C828200WUd> getImages(Context context, boolean z, int i, int i2, C0WWE c0wwe) {
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        C0WW9 querySelectionParams = getQuerySelectionParams(c0wwe, i2, i);
        String[] strArr = null;
        if (!z) {
            String str = querySelectionParams.LIZJ;
            if (str != null && str.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            String strAppendSelection = "mime_type not like ?";
            if (!z2) {
                String str2 = querySelectionParams.LIZJ;
                if (str2 != null) {
                    strAppendSelection = appendSelection(str2, "mime_type not like ?");
                } else {
                    strAppendSelection = null;
                }
            }
            querySelectionParams.LIZJ = strAppendSelection;
            querySelectionParams.LIZLLL.add("%gif%");
        }
        if (querySelectionParams.LIZLLL.size() > 0) {
            strArr = (String[]) querySelectionParams.LIZLLL.toArray(new String[0]);
        }
        if (i <= 0) {
            return getImagesForLocalPath(context, querySelectionParams.LIZJ, strArr, querySelectionParams.LIZ);
        }
        String str3 = querySelectionParams.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(querySelectionParams.LIZ);
        sb.append(querySelectionParams.LIZIZ);
        return getImagesForLocalPath(context, str3, strArr, StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ImageChooseDialog(Context mContext, int i, ArrayList<C828200WUd> arrayList, boolean z, boolean z2, Integer num, Function1<? super ArrayList<C828200WUd>, Unit> onResult, JSONObject jSONObject) {
        super(mContext, num);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.mMaxSelectNum = i;
        this.mInputMediaModels = arrayList;
        this.mUploadAfterSelected = z2;
        this.specifyPortraitWidth = num;
        this.onResult = onResult;
        this.params = jSONObject;
        this.mMediaModels = new ArrayList<>();
        this.mPageSize = 100;
        this.onImageChooseListener = new ALambdaS904S0100000_20(this, 27);
        this.onImageSummaryCancelListener = new ALambdaS886S0100000_2(this, 15);
    }
}
