package com.bytedance.android.live.broadcast.category.ui;

import X.C04YA;
import X.C2359291HGy;
import X.InterfaceC1485280oe3;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryViewModel;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PreviewCategoryEditFragment extends C04YA implements View.OnTouchListener {
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 30));

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/category/ui/PreviewCategoryEditFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PreviewCategoryEditFragment";
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return true;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public static HashMap uV() {
        String currentUserIdStr;
        HashMap map = new HashMap();
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        if (interfaceC1485280oe3User != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        map.put("anchor_id", String.valueOf(currentUserIdStr));
        map.put("request_page", "live_start");
        return map;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, this);
        TextView textView = (TextView) _$_findCachedViewById(R.id.c8q);
        CategoryNode categoryNode = (CategoryNode) ((LiveData) ((PreviewCategoryViewModel) this.d.getValue()).g.getValue()).getValue();
        if (categoryNode != null) {
            str = categoryNode.title;
        } else {
            str = null;
        }
        textView.setText(str);
        _$_findCachedViewById(R.id.jsv).requestFocus();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c7y), new ACListenerS40S0100000_2(this, 167));
        ((TextView) _$_findCachedViewById(R.id.c7y)).setEnabled(false);
        ((TextView) _$_findCachedViewById(R.id.jsv)).addTextChangedListener(new TextWatcher() { // from class: X.05gm
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                boolean z;
                TextView textView2 = (TextView) this.a._$_findCachedViewById(R.id.c7y);
                if (charSequence != null && charSequence.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                textView2.setEnabled(!z);
            }
        });
        C2359291HGy.LIZLLL().sendLog("livesdk_room_other_content_show", uV(), new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d385c, viewGroup, false);
    }
}
