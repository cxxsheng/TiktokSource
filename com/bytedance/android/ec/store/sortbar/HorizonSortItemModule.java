package com.bytedance.android.ec.store.sortbar;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HorizonSortItemModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "HorizonSortItemModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new QFragmentPresenter(fragment) { // from class: X.0NRG
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                }

                @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
                public final void onBind(QModel qModel) {
                    C0NR5 c0nr5;
                    if ((qModel instanceof C0NR5) && (c0nr5 = (C0NR5) qModel) != null) {
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("chenlong_hz_筛选");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onBind=");
                        sb.append(c0nr5.b);
                        sb.append(',');
                        sb.append(c0nr5.c);
                        eCLoggerTag.d(StringBuilderCache.release(sb));
                        TextView textView = (TextView) getQuery().find(R.id.yq9).view();
                        ImageView imageView = (ImageView) getQuery().find(R.id.nj4).view();
                        View view = getQuery().find(R.id.nfe).view();
                        textView.setText(c0nr5.b);
                        if (c0nr5.d) {
                            imageView.setVisibility(0);
                            if (c0nr5.c) {
                                if (c0nr5.e == 0) {
                                    imageView.setImageResource(R.drawable.__res_0x7f081ba0);
                                } else {
                                    imageView.setImageResource(R.drawable.__res_0x7f081b9f);
                                }
                            } else {
                                imageView.setImageResource(R.drawable.__res_0x7f081ba1);
                            }
                        } else {
                            imageView.setVisibility(8);
                        }
                        if (c0nr5.g) {
                            view.setVisibility(0);
                        } else {
                            view.setVisibility(8);
                        }
                        if (c0nr5.c) {
                            textView.setTextColor(PluginResourcesKt.color(getQContext().context(), R.color.__res_0x7f060b30));
                        } else {
                            textView.setTextColor(PluginResourcesKt.color(getQContext().context(), R.color.__res_0x7f060b40));
                            textView.setTypeface(Typeface.defaultFromStyle(0));
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS40S0100000_2(c0nr5, 60));
                    }
                }
            };
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonSortItemModule(View itemView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
