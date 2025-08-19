package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RevisitAreaBizTag;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aD9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930440aD9 extends AbstractC930460aDB {
    public static final /* synthetic */ int g = 0;
    public final InterfaceC930500aDF c;
    public final DuxTextView d;
    public final DuxImageView e;
    public final DuxTextView f;

    @Override // X.AbstractC930460aDB
    public final void h2() {
        String strLJFF;
        DuxTextView duxTextView = this.d;
        String strLJ = null;
        if (duxTextView != null) {
            C930450aDA c930450aDA = this.a;
            if (c930450aDA != null) {
                strLJFF = c930450aDA.LJFF();
            } else {
                strLJFF = null;
            }
            duxTextView.setText(strLJFF);
        }
        DuxTextView duxTextView2 = this.f;
        if (duxTextView2 != null) {
            C930450aDA c930450aDA2 = this.a;
            if (c930450aDA2 != null) {
                strLJ = c930450aDA2.LJ();
            }
            duxTextView2.setText(strLJ);
        }
        i2();
    }

    public final void i2() {
        ImageModel imageModelLIZ;
        List<String> list;
        Context context;
        C930450aDA c930450aDA = this.a;
        if (c930450aDA != null && (imageModelLIZ = c930450aDA.LIZ()) != null && (list = imageModelLIZ.mUrls) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
            InterfaceC931920aFX interfaceC931920aFX = this.b;
            if (interfaceC931920aFX != null) {
                context = interfaceC931920aFX.getContext();
            } else {
                context = null;
            }
            lightenImageRequestBuilderLoad.with(context);
            lightenImageRequestBuilderLoad.callerId("LivePasterCommonVH");
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0aDC
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    DuxImageView duxImageView = this.a.e;
                    if (duxImageView != null) {
                        duxImageView.setVisibility(8);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap == null) {
                        DuxImageView duxImageView = this.a.e;
                        if (duxImageView != null) {
                            duxImageView.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    DuxImageView duxImageView2 = this.a.e;
                    if (duxImageView2 != null) {
                        duxImageView2.setVisibility(0);
                    }
                    DuxImageView duxImageView3 = this.a.e;
                    if (duxImageView3 != null) {
                        duxImageView3.setImageBitmap(bitmap);
                    }
                }
            });
            return;
        }
        DuxImageView duxImageView = this.e;
        if (duxImageView == null) {
            return;
        }
        duxImageView.setVisibility(8);
    }

    @Override // X.AbstractC930460aDB
    public final void onCellShow() {
        C930450aDA c930450aDA;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        C930450aDA c930450aDA2 = this.a;
        boolean zBooleanValue = false;
        if (c930450aDA2 != null && c930450aDA2.LJI) {
            return;
        }
        String str = C932210aG0.LIZ;
        InterfaceC931920aFX interfaceC931920aFX = this.b;
        if (interfaceC931920aFX != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.e) != null && (value = mutableLiveData.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        }
        if (C932210aG0.LIZIZ(zBooleanValue) && (c930450aDA = this.a) != null) {
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            LiveChannelLogger.LJII(c930450aDA);
        }
    }

    @Override // X.AbstractC930460aDB
    public final void LLJLL() {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<RevisitAreaBizTag> mutableLiveData;
        C930450aDA c930450aDA;
        Integer numValueOf;
        Context context;
        ILiveService liveService;
        String strLIZLLL;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ2;
        MutableLiveData<Boolean> mutableLiveData2;
        String str;
        String str2;
        C930450aDA c930450aDA2 = this.a;
        if (c930450aDA2 != null && c930450aDA2.LJI) {
            return;
        }
        if (c930450aDA2 != null) {
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            HashMap map = new HashMap();
            map.put("module_name", c930450aDA2.LIZJ());
            if (c930450aDA2.LIZIZ()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("is_onlive", str);
            map.put("tag_text", String.valueOf(c930450aDA2.LJ()));
            if (c930450aDA2.LJI() == 3) {
                if (c930450aDA2.LIZIZ()) {
                    str2 = "my_program";
                } else {
                    str2 = "vs_match";
                }
                map.put("to_page", str2);
            }
            LiveChannelLogger.LJIIJJI("livesdk_tab_module_click", map);
        }
        InterfaceC931920aFX interfaceC931920aFX = this.b;
        if (interfaceC931920aFX != null && (liveTabFeedCommonViewModelLIZ2 = interfaceC931920aFX.LIZ()) != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZ2.f13754t) != null) {
            mutableLiveData2.setValue(Boolean.TRUE);
        }
        InterfaceC931920aFX interfaceC931920aFX2 = this.b;
        if (interfaceC931920aFX2 != null && (context = interfaceC931920aFX2.getContext()) != null && (liveService = TTLiveService.getLiveService()) != null) {
            C930450aDA c930450aDA3 = this.a;
            if (c930450aDA3 == null || (strLIZLLL = c930450aDA3.LIZLLL()) == null) {
                strLIZLLL = "";
            }
            liveService.handleSchema(context, Uri.parse(strLIZLLL));
        }
        InterfaceC931920aFX interfaceC931920aFX3 = this.b;
        if (interfaceC931920aFX3 != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX3.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.A) != null && (c930450aDA = this.a) != null && (numValueOf = Integer.valueOf(c930450aDA.LJI())) != null) {
            if (numValueOf.intValue() == 1) {
                mutableLiveData.setValue(RevisitAreaBizTag.FOLLOW);
            } else if (numValueOf.intValue() == 3) {
                mutableLiveData.setValue(RevisitAreaBizTag.APPOINT);
            } else {
                if (numValueOf.intValue() != 2) {
                    return;
                }
                mutableLiveData.setValue(RevisitAreaBizTag.HISTORY_RECORD);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0034  */
    @Override // X.AbstractC930460aDB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind() {
        /*
            r5 = this;
            X.0aDA r0 = r5.a
            r4 = 0
            if (r0 == 0) goto L34
            boolean r1 = r0.LJI
            r0 = 1
            if (r1 != r0) goto L34
        La:
            r3 = 0
            if (r0 == 0) goto L36
            android.view.View r1 = r5.itemView
            r0 = 4
            r1.setVisibility(r0)
            com.bytedance.dux.text.DuxTextView r1 = r5.d
            if (r1 == 0) goto L22
            X.0aDA r0 = r5.a
            if (r0 == 0) goto L32
            java.lang.String r0 = r0.LJFF()
        L1f:
            r1.setText(r0)
        L22:
            com.bytedance.dux.text.DuxTextView r1 = r5.f
            if (r1 == 0) goto L31
            X.0aDA r0 = r5.a
            if (r0 == 0) goto L2e
            java.lang.String r3 = r0.LJ()
        L2e:
            r1.setText(r3)
        L31:
            return
        L32:
            r0 = r3
            goto L1f
        L34:
            r0 = 0
            goto La
        L36:
            X.0aDF r0 = r5.c
            int r1 = r0.getItemWidth()
            android.view.View r0 = r5.itemView
            int r0 = r0.getWidth()
            if (r1 == r0) goto L55
            android.view.View r2 = r5.itemView
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            X.0aDF r0 = r5.c
            int r0 = r0.getItemWidth()
            r1.width = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
        L55:
            android.view.View r0 = r5.itemView
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L62
            android.view.View r0 = r5.itemView
            r0.setVisibility(r4)
        L62:
            com.bytedance.dux.text.DuxTextView r1 = r5.d
            if (r1 == 0) goto L71
            X.0aDA r0 = r5.a
            if (r0 == 0) goto L84
            java.lang.String r0 = r0.LJFF()
        L6e:
            r1.setText(r0)
        L71:
            com.bytedance.dux.text.DuxTextView r1 = r5.f
            if (r1 == 0) goto L80
            X.0aDA r0 = r5.a
            if (r0 == 0) goto L7d
            java.lang.String r3 = r0.LJ()
        L7d:
            r1.setText(r3)
        L80:
            r5.i2()
            return
        L84:
            r0 = r3
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C930440aD9.bind():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C930440aD9(View itemView, InterfaceC930500aDF callBack) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.c = callBack;
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s49);
        this.e = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s48);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s47);
    }
}
