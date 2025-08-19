package X;

import X.C0TIK;
import X.C2317371Fga;
import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishSettingType;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishSettingPanel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import dmt.av.video.SynthesisSettingsResolverKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0TAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746760TAx {
    public static final /* synthetic */ int LJ = 0;
    public PublishSettingPanel LIZ;
    public InterfaceC1386040m3z LIZIZ;
    public String LIZJ = "direct_click";
    public boolean LIZLLL = true;

    public final void LJ() {
        PublishSettingPanel publishSettingPanel = this.LIZ;
        if (publishSettingPanel != null) {
            publishSettingPanel.update();
        }
    }

    public final int LIZ() {
        Dialog dialog;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        PublishSettingPanel publishSettingPanel = this.LIZ;
        if (publishSettingPanel != null && (dialog = publishSettingPanel.getDialog()) != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            return viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getHeight();
        }
        return 381;
    }

    public static void LIZJ(final FragmentActivity context, final CommonItemView videoSyncItem, final VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoSyncItem, "videoSyncItem");
        Intrinsics.checkNotNullParameter(model, "model");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(videoSyncItem, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0TAN
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                XiguaVideoSyncHelper.LIZ.getClass();
                XiguaVideoSyncHelper.LIZIZ(context, model, videoSyncItem, new C0T9Q[0], null, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1000L);
            }
        });
    }

    public final void LIZIZ(final FragmentActivity activity, List publishSettingList, final VideoPublishEditModel source, CheckBox mSaveCheck, final View publishSettingBtn, final VideoPublishEditModel shortVideoContext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(publishSettingList, "publishSettingList");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mSaveCheck, "mSaveCheck");
        Intrinsics.checkNotNullParameter(publishSettingBtn, "publishSettingBtn");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        final ArrayList arrayList = (ArrayList) publishSettingList;
        if (arrayList.isEmpty()) {
            mSaveCheck.setVisibility(4);
            publishSettingBtn.setVisibility(8);
            return;
        }
        int i = 1;
        if (arrayList.size() == 1 && ((C746740TAv) arrayList.get(0)).LIZ == PublishSettingType.SAVE_LOCAL) {
            mSaveCheck.setChecked(((C746740TAv) arrayList.get(0)).LJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(mSaveCheck, new CompoundButton.OnCheckedChangeListener() { // from class: X.0TAy
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    arrayList.get(0).LJ = z;
                    arrayList.get(0).LJFF.invoke(Boolean.valueOf(z));
                }
            });
            return;
        }
        publishSettingBtn.setVisibility(0);
        mSaveCheck.setVisibility(4);
        C05U6.LIZ(publishSettingBtn);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(publishSettingBtn, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0TAS
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                C746760TAx.LIZLLL(this.d, activity.getSupportFragmentManager(), arrayList, VideoPublishEditModelExtKt.LJIL(source), false, 0, null, null, shortVideoContext, 120);
                C746710TAs.LIZIZ(arrayList);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1000L);
            }
        });
        C0TB0 c0tb0 = new C0TB0() { // from class: X.0TCr
            @Override // X.C0TB0
            public final boolean isShow() {
                C2317371Fga.LJIIL.getClass();
                if (SharePrefCache.inst().hasShowHighQualityVideoTips().getCache().booleanValue() || SynthesisSettingsResolverKt.LJFF(new C0TEQ(source).LIZIZ(0)) != 1) {
                    return false;
                }
                return true;
            }

            @Override // X.C0TB0
            public final void show() {
                final int iLJ;
                C746760TAx c746760TAx = this;
                Activity activity2 = activity;
                C1386130m48 c1386130m48 = new C1386130m48();
                String string = activity.getString(R.string.__res_0x7f1100aa);
                C1386110m46 c1386110m46 = c1386130m48.LIZ;
                c1386110m46.LJIIL = string;
                c1386110m46.LJ = true;
                c746760TAx.LIZIZ = CreativeStylePopoverFactory.LIZ(activity2, 1303, c1386130m48);
                InterfaceC1386040m3z interfaceC1386040m3z = this.LIZIZ;
                if (interfaceC1386040m3z != null) {
                    iLJ = interfaceC1386040m3z.LJ();
                } else {
                    iLJ = 0;
                }
                final View view = publishSettingBtn;
                final C746760TAx c746760TAx2 = this;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0TCs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1386040m3z interfaceC1386040m3z2 = c746760TAx2.LIZIZ;
                        if (interfaceC1386040m3z2 != null) {
                            View view2 = view;
                            int i2 = iLJ;
                            interfaceC1386040m3z2.LIZLLL(view2, 48, i2 - 150.0f, (-i2) + view2.getMeasuredWidth());
                        }
                    }
                });
                C2317371Fga.LJIIL.getClass();
                new C0TCZ().LIZ(Boolean.TRUE);
            }
        };
        HashMap<Integer, C0TB0> map = C746780TAz.LIZ;
        map.put(2, c0tb0);
        int size = map.size();
        C2317371Fga.LJIILLIIL.getClass();
        if (size != C3210016f.LIZ()) {
            return;
        }
        while (true) {
            C0TB0 c0tb02 = C746780TAz.LIZ.get(Integer.valueOf(i));
            if (c0tb02 != null && c0tb02.isShow()) {
                c0tb02.show();
                break;
            } else {
                i++;
                if (i >= 4) {
                    break;
                }
            }
        }
        C746780TAz.LIZ.clear();
    }

    public static void LIZLLL(final C746760TAx c746760TAx, FragmentManager fragmentManager, List publishSettingList, final String contentType, boolean z, int i, PopupWindow.OnDismissListener onDismissListener, HashMap map, BaseShortVideoContext shortVideoContext, int i2) {
        final HashMap extra = map;
        PopupWindow.OnDismissListener onDismissListener2 = onDismissListener;
        int i3 = i;
        final boolean z2 = z;
        if ((i2 & 4) != 0) {
            contentType = "";
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        if ((i2 & 16) != 0) {
            i3 = 0;
        }
        if ((i2 & 32) != 0) {
            onDismissListener2 = null;
        }
        if ((i2 & 64) != 0) {
            extra = new HashMap();
        }
        c746760TAx.getClass();
        Intrinsics.checkNotNullParameter(publishSettingList, "publishSettingList");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII("click_advanced_settings", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.util.VideoPublishActivityDTInsulateUtil$showPublishSettingPanel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                if (z2) {
                    str = "video_edit_page";
                } else {
                    str = "video_post_page";
                }
                creativeMobEvent.appendParam("enter_from", str);
                C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
                if (currentUser != null && currentUser.isSecret()) {
                    str2 = "private";
                } else {
                    str2 = "public";
                }
                creativeMobEvent.appendParam("account_type", str2);
                creativeMobEvent.appendParam("content_type", contentType);
                creativeMobEvent.appendParam("enter_type", c746760TAx.LIZJ);
                creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) extra);
                return Unit.INSTANCE;
            }
        });
        C0TE1 c0te1 = PublishSettingPanel.Companion;
        String str = c746760TAx.LIZJ;
        c0te1.getClass();
        c746760TAx.LIZ = C0TE1.LIZ(fragmentManager, publishSettingList, str, z2, i3, shortVideoContext, onDismissListener2);
    }
}
