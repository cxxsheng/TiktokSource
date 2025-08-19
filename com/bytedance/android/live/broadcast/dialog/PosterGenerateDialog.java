package com.bytedance.android.live.broadcast.dialog;

import X.C1410530mhU;
import X.C1445590nc2;
import X.C1621630sBy;
import X.C442650HHg;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.OutputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PosterGenerateDialog extends DialogFragment {
    public static final C1445590nc2 Companion = new C1445590nc2();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public boolean isSavingPoster;
    public C1410530mhU posterInfo;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void onSaveFail() {
        this.isSavingPoster = false;
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119010));
    }

    public final void onSaveSuccess() {
        this.isSavingPoster = false;
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119012));
    }

    private final void showLoading() {
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id.loading);
        if (liveDoubleColorBallAnimationView != null) {
            liveDoubleColorBallAnimationView.setVisibility(0);
            liveDoubleColorBallAnimationView.startAnimate();
        }
    }

    public final void hideLoading() {
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id.loading);
        if (liveDoubleColorBallAnimationView != null) {
            liveDoubleColorBallAnimationView.setVisibility(4);
            liveDoubleColorBallAnimationView.stopAnimate();
        }
    }

    public final void onSavePosterToLocal() {
        Bitmap drawingCache;
        boolean zCompress;
        ContentResolver contentResolver;
        Uri uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert;
        Context context;
        ContentResolver contentResolver2;
        OutputStream outputStreamOpenOutputStream;
        C1410530mhU c1410530mhU = this.posterInfo;
        if (c1410530mhU != null) {
            generateImagePath(c1410530mhU);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.drl);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.buildDrawingCache();
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.drl);
        if (view_$_findCachedViewById2 != null && (drawingCache = view_$_findCachedViewById2.getDrawingCache()) != null) {
            Context context2 = getContext();
            if (context2 != null && (contentResolver = context2.getContentResolver()) != null && (uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new ContentValues())) != null && (context = getContext()) != null && (contentResolver2 = context.getContentResolver()) != null && (outputStreamOpenOutputStream = contentResolver2.openOutputStream(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert)) != null) {
                zCompress = drawingCache.compress(Bitmap.CompressFormat.JPEG, 90, outputStreamOpenOutputStream);
            } else {
                zCompress = false;
            }
            RxUtilKt.LIZIZ(Observable.just(Boolean.valueOf(zCompress)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 137), 84), new AConsumerS117S0100000_30((Function1) new ALambdaS887S0100000_3(this, 3), 84)), this.compositeDisposable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Integer] */
    private final void initView() {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        View view_$_findCachedViewById;
        GenericDraweeHierarchy genericDraweeHierarchy;
        String strValueOf = ProfileManager.VERSION;
        showLoading();
        C1410530mhU c1410530mhU = this.posterInfo;
        if (c1410530mhU != null) {
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) _$_findCachedViewById(R.id.wzu);
            if (simpleDraweeView != null) {
                simpleDraweeView.setImageURI(c1410530mhU.LJFF);
            }
            DraweeView draweeView = (DraweeView) _$_findCachedViewById(R.id.wzu);
            if (draweeView != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
                genericDraweeHierarchy.setActualImageFocusPoint(new PointF(0.0f, 0.0f));
            }
            SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) _$_findCachedViewById(R.id.wzt);
            if (simpleDraweeView2 != null) {
                simpleDraweeView2.setImageURI(c1410530mhU.LIZ);
            }
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_user_name);
            if (textView != null) {
                textView.setText(c1410530mhU.LIZJ);
            }
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_title);
            if (textView2 != null) {
                textView2.setText(c1410530mhU.LIZLLL);
            }
            TextView textView3 = (TextView) _$_findCachedViewById(R.id.tv_description);
            if (textView3 != null) {
                textView3.setText(c1410530mhU.LJ);
            }
            ((IHostShare) ServiceManager.LJIIJ(IHostShare.class)).getQrCodeInfo(4, c1410530mhU.LIZIZ, new ALambdaS914S0100000_30(this, 136));
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1410530mhU.LJI);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro.di.pos13", "inv", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("PosterGenerateDialog", "background color parse fail", th);
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._4ob_res_0x7f0ac6ea);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setBackground(new ColorDrawable(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor));
            }
            try {
                strValueOf = Integer.valueOf(ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 0));
                if (strValueOf != 0 && (view_$_findCachedViewById = _$_findCachedViewById(R.id.zm6)) != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setGradientType(0);
                    gradientDrawable.setColors(new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, strValueOf.intValue()});
                    gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
                    view_$_findCachedViewById.setBackground(gradientDrawable);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.l.bro.di.pos13", "inv", "java/lang/Throwable", strValueOf);
                ALogger.e("PosterGenerateDialog", "background color parse fail", th2);
            }
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.i5__res_0x7f0a3e95);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS41S0100000_3(this, 19));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c38);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.compositeDisposable.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(-1, -2);
                window.setGravity(17);
            }
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    private final String generateImagePath(C1410530mhU c1410530mhU) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C442650HHg.LIZ()).getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("liveAnchorColumn");
        String strRelease = StringBuilderCache.release(sb);
        if (!new File(strRelease).exists()) {
            new File(strRelease).mkdir();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(str);
        sb2.append("poster_");
        sb2.append(c1410530mhU.LIZIZ);
        sb2.append('_');
        sb2.append(System.currentTimeMillis());
        return StringBuilderCache.release(sb2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 206));
        initView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d3a69, viewGroup);
    }
}
