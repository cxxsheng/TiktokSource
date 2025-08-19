package com.bytedance.android.livesdk.interactivity.roomintro.v2.secondarydialog;

import X.C05F3;
import X.C0PBC;
import X.C1407905Wg;
import X.C291080BMh;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS94S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.interactivity.api.roomintro.api.LabelGroup;
import com.bytedance.android.livesdk.interactivity.roomintro.v2.RoomIntroDataSource;
import com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RoomIntroLabelSelectDialog extends LiveDialogFragment {
    public static final C291080BMh Companion = new Object() { // from class: X.0BMh
    };
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public RoomIntroDataSource dataSource;
    public Integer roomIntroDialogHeight;
    public View rootView;
    public ViewGroup tagGroupContainer;
    public TextView title;

    private final void initTitle() {
        PropertyOwner propertyOwner;
        Observable observableLIZJ;
        Disposable disposableSubscribe;
        RoomIntroDataSource roomIntroDataSource = this.dataSource;
        if (roomIntroDataSource != null && (propertyOwner = roomIntroDataSource.LJIJI) != null && (observableLIZJ = C0PBC.LIZJ(propertyOwner)) != null && (disposableSubscribe = observableLIZJ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 580), 344))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.compositeDisposable);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb6);
        setShouldUseNewPanel(true);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.compositeDisposable.clear();
        RoomIntroDataSource roomIntroDataSource = this.dataSource;
        if (roomIntroDataSource != null) {
            roomIntroDataSource.LJIIZILJ.LIZJ(Unit.INSTANCE);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    private final void createLabelGroupLayout(LabelGroup labelGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d415a, this.tagGroupContainer, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            return;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hyd);
        if (textView != null) {
            textView.setText(labelGroup.getGroupText());
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xpj);
        if (viewGroup == null) {
            return;
        }
        List<RoomIntroLabel> labels = labelGroup.getLabels();
        if (labels != null) {
            for (RoomIntroLabel label : labels) {
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1407905Wg c1407905Wg = new C1407905Wg(context);
                viewGroup.addView(c1407905Wg);
                Intrinsics.checkNotNullParameter(label, "label");
                c1407905Wg.d = label;
                String str = label.typeName;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                String str3 = label.labelText;
                if (str3 != null) {
                    str2 = str3;
                }
                TextView textView2 = c1407905Wg.c;
                if (textView2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append((char) 65306);
                    sb.append(str2);
                    textView2.setText(StringBuilderCache.release(sb));
                }
                c1407905Wg.LIZ(label.selected);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1407905Wg, C05F3.LIZ(500L, new ALambdaS479S0200000_6(this, c1407905Wg, 62)));
            }
        }
        ViewGroup viewGroup2 = this.tagGroupContainer;
        if (viewGroup2 != null) {
            viewGroup2.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        List<LabelGroup> list;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Integer num = this.roomIntroDialogHeight;
        if (num != null) {
            int iIntValue = num.intValue();
            View view2 = this.rootView;
            if (view2 != null) {
                LayoutParamExtensionsKt.LJIIJ(view2, iIntValue);
            }
        }
        initTitle();
        RoomIntroDataSource roomIntroDataSource = this.dataSource;
        if (roomIntroDataSource != null && (list = roomIntroDataSource.LIZJ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                createLabelGroupLayout((LabelGroup) it.next());
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3aa1, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ViewGroup viewGroup2 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
        } else {
            textView = null;
        }
        this.title = textView;
        View view = this.rootView;
        if (view != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zye);
        }
        this.tagGroupContainer = viewGroup2;
        View view2 = this.rootView;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.an__res_0x7f0a08d2)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 785));
        }
        return this.rootView;
    }
}
