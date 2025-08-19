package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RevisitAreaBizTag;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aEq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931490aEq extends AbstractC931660aF7 {
    public static final /* synthetic */ int f = 0;
    public final CircleImageView c;
    public final DuxTextView d;
    public final RunnableC931510aEs e;

    @Override // X.AbstractC931660aF7
    public final void j2() {
        bind();
    }

    @Override // X.AbstractC931660aF7
    public final void i2() {
        MainThreadPostUtils.LIZLLL(this.e);
    }

    @Override // X.AbstractC931660aF7
    public final void bind() {
        String str;
        String strLIZJ;
        C930420aD7 c930420aD7;
        C930420aD7 c930420aD72;
        ImageModel imageModelLIZ;
        List<String> list;
        CircleImageView circleImageView = this.c;
        C931600aF1 c931600aF1 = this.a;
        if (c931600aF1 != null && (c930420aD72 = c931600aF1.LIZIZ) != null && (imageModelLIZ = c930420aD72.LIZ()) != null && (list = imageModelLIZ.mUrls) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        } else {
            str = null;
        }
        FrescoHelper.bindImage((RemoteImageView) circleImageView, str);
        DuxTextView duxTextView = this.d;
        if (duxTextView != null) {
            C931600aF1 c931600aF12 = this.a;
            if (c931600aF12 == null || (c930420aD7 = c931600aF12.LIZIZ) == null || (strLIZJ = c930420aD7.LIZJ()) == null) {
                strLIZJ = "观看记录";
            }
            duxTextView.setText(strLIZJ);
        }
    }

    @Override // X.AbstractC931660aF7
    public final void onCellShow() {
        boolean zBooleanValue;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        String str = C932210aG0.LIZ;
        InterfaceC931920aFX interfaceC931920aFX = this.b;
        if (interfaceC931920aFX != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.e) != null && (value = mutableLiveData.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (C932210aG0.LIZIZ(zBooleanValue)) {
            MainThreadPostUtils.LIZJ(this.e, C932210aG0.LIZJ);
        }
    }

    @Override // X.AbstractC931660aF7
    public final void LLJLL() {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<RevisitAreaBizTag> mutableLiveData;
        Context context;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ2;
        MutableLiveData<Boolean> mutableLiveData2;
        C930420aD7 c930420aD7;
        String strLIZIZ;
        ILiveService liveService;
        InterfaceC931920aFX interfaceC931920aFX = this.b;
        if (interfaceC931920aFX != null && (context = interfaceC931920aFX.getContext()) != null) {
            C931600aF1 c931600aF1 = this.a;
            if (c931600aF1 != null && (c930420aD7 = c931600aF1.LIZIZ) != null && (strLIZIZ = c930420aD7.LIZIZ()) != null && (liveService = TTLiveService.getLiveService()) != null) {
                liveService.handleSchema(context, Uri.parse(strLIZIZ));
            }
            InterfaceC931920aFX interfaceC931920aFX2 = this.b;
            if (interfaceC931920aFX2 != null && (liveTabFeedCommonViewModelLIZ2 = interfaceC931920aFX2.LIZ()) != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZ2.f13754t) != null) {
                mutableLiveData2.setValue(Boolean.TRUE);
            }
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            HashMap map = new HashMap();
            map.put("module_name", "my_history_live_cover");
            LiveChannelLogger.LJIIJJI("livesdk_tab_module_click", map);
        }
        InterfaceC931920aFX interfaceC931920aFX3 = this.b;
        if (interfaceC931920aFX3 != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX3.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.A) != null) {
            mutableLiveData.setValue(RevisitAreaBizTag.HISTORY_RECORD);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C931490aEq(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_record_icon);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_record_name_tv);
        this.e = RunnableC931510aEs.a;
    }
}
