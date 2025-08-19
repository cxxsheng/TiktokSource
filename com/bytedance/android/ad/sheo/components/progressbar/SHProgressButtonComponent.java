package com.bytedance.android.ad.sheo.components.progressbar;

import android.content.Context;
import com.bytedance.android.ad.sheo.EventDelegate;
import com.bytedance.android.ad.sheo.SHComponent;
import com.bytedance.android.ad.sheo.SHEngine;
import com.bytedance.android.ad.sheo.animation.SHAnimationUtil;
import com.bytedance.android.ad.sheo.components.progressbar.SHProgressButtonComponent;
import com.bytedance.android.ad.sheo.utils.SHUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SHProgressButtonComponent extends SHComponent<SHProgressBar> implements EventDelegate {
    public static final Companion Companion = new Companion();
    public String activeText;
    public BusinessHelper businessHelper;
    public boolean canFlash;
    public String currentButtonStatus;
    public String currentButtonText;
    public String finishedText;
    public String flashedColor;
    public String initColor;
    public String installedText;
    public boolean isFlashed;
    public float lastProgress;
    public String normalColor;
    public String normalText;
    public String pausedText;
    public String progressBgColor;
    public String progressColor;
    public String textColor;

    public static final class Companion {
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public boolean interceptClickEvent() {
        return true;
    }

    private final JSONObject getComponentData() {
        return getEngine().getComponentData$sheo_core_release();
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public SHProgressBar createView() {
        return new SHProgressBar(getMContext());
    }

    private final void renderProgress() {
        float f = getFloatProperties()[16];
        float f2 = getFloatProperties()[19];
        if (f != 0.0f || f2 != 0.0f) {
            getMView().setCornerRadius(f, f2);
        }
        getMView().setProgressColor(SHUtils.INSTANCE.parseColor(this.progressColor, 0));
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void renderSelf() {
        super.renderSelf();
        parseProperties();
        SHUtils sHUtils = SHUtils.INSTANCE;
        sHUtils.executeInIOThread(new Runnable() { // from class: X.18m8
            @Override // java.lang.Runnable
            public final void run() {
                SHProgressButtonComponent.renderSelf$lambda$0(this.a);
            }
        });
        setBackground(sHUtils.parseColor(this.normalColor, 0));
        renderText();
        renderProgress();
    }

    private final void renderText() {
        getMView().setText(this.normalText);
        getMView().setTextSize((int) getFloatProperties()[24]);
        int i = getIntProperties()[1];
        if (i > 4) {
            getMView().setFontWeight(i);
        }
        getMView().setTextColor(SHUtils.INSTANCE.parseColor(this.textColor, -1));
    }

    private final void parseProperties() {
        String strOptString;
        this.textColor = getNotEmpty(getStringProperties()[12], "#FFFFFF");
        String str = "#FA2D6CFF";
        this.normalColor = getNotEmpty(getStringProperties()[11], "#FA2D6CFF");
        this.initColor = getNotEmpty(getStringProperties()[13], "#FFFFFF14");
        this.progressColor = getNotEmpty(getStringProperties()[14], "#3F3F3FFF");
        this.progressBgColor = getNotEmpty(getStringProperties()[15], "#FFFFFF14");
        String notEmpty = getNotEmpty(getStringProperties()[16], "查看详情");
        this.normalText = notEmpty;
        this.currentButtonText = notEmpty;
        this.activeText = getNotEmpty(getStringProperties()[17], "{progress}%");
        this.pausedText = getNotEmpty(getStringProperties()[18], "继续下载");
        this.finishedText = getNotEmpty(getStringProperties()[19], "点击安装");
        this.installedText = getNotEmpty(getStringProperties()[20], "立即打开");
        JSONObject componentData = getComponentData();
        if (componentData != null && (strOptString = componentData.optString("button_background_color")) != null && strOptString.length() != 0) {
            str = strOptString;
        }
        this.flashedColor = str;
        this.businessHelper.setBusinessData(new JSONObject(getNotEmpty(getStringProperties()[21], "{}")));
    }

    public static final void renderSelf$lambda$0(SHProgressButtonComponent this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.businessHelper.subscribeDownloader();
    }

    @Override // com.bytedance.android.ad.sheo.EventDelegate
    public boolean canHandle(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return Intrinsics.areEqual(eventName, "app_ad_event");
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void onViewCreated(SHProgressBar view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated((SHProgressButtonComponent) view);
        getEngine().addEventDelegate$sheo_core_release(this);
        this.businessHelper.setClickListener(getMView());
    }

    private final String getNotEmpty(String str, String str2) {
        if (str == null || str.length() == 0) {
            return str2;
        }
        return str;
    }

    private final long safeToLong(String str, long j) {
        if (str != null && str.length() != 0) {
            return Long.parseLong(str);
        }
        return j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHProgressButtonComponent(Context context, SHEngine engine) {
        super(context, engine);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.businessHelper = new BusinessHelper(engine);
        this.currentButtonStatus = "idle";
        this.currentButtonText = "";
        this.textColor = "";
        this.normalColor = "";
        this.initColor = "";
        this.progressColor = "";
        this.progressBgColor = "";
        this.normalText = "";
        this.activeText = "";
        this.pausedText = "";
        this.finishedText = "";
        this.installedText = "";
        this.flashedColor = "";
        this.canFlash = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    @Override // com.bytedance.android.ad.sheo.EventDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleEvent(java.lang.String r14, org.json.JSONObject r15) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.sheo.components.progressbar.SHProgressButtonComponent.handleEvent(java.lang.String, org.json.JSONObject):void");
    }

    private final void updateTextAndProgress(String str, String str2, float f, boolean z) {
        getMView().setText(str);
        if (z) {
            if (this.lastProgress > 0.0f && f < 1.0f) {
                getMView().setProgress(this.lastProgress);
            } else {
                getMView().setProgress(this.lastProgress);
                this.lastProgress = f;
            }
        } else {
            getMView().setProgress(f);
        }
        setBackground(SHUtils.INSTANCE.parseColor(str2, 0));
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void playTransitionAnimation(int i, int i2, Object to, int i3, int i4) {
        Intrinsics.checkNotNullParameter(to, "to");
        if (i == 211) {
            this.isFlashed = true;
            if (!this.canFlash) {
                return;
            }
            SHAnimationUtil.INSTANCE.playTransitionAnimation(201, getMView(), i2, this.initColor, to, i3, i4, null);
            return;
        }
        super.playTransitionAnimation(i, i2, to, i3, i4);
    }
}
