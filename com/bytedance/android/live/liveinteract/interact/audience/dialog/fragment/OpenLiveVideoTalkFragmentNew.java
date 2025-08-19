package com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment;

import X.C1621630sBy;
import X.C1895530zJk;
import X.C309430Bxq;
import X.C311620C3h;
import X.InterfaceC1882570yyq;
import Y.ACListenerS74S0100000_37;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class OpenLiveVideoTalkFragmentNew extends LiveDialogFragment {
    public static final C311620C3h Companion = new Object() { // from class: X.0C3h
    };
    public Context activity;
    public boolean autoOpen;
    public ImageView bigWindowLayoutIv;
    public View bigWindowLayoutll;
    public InterfaceC1882570yyq callback;
    public ImageView dynamicLayoutIcon;
    public TextView dynamicLayoutInfo;
    public ImageView dynamicLayoutIv;
    public TextView dynamicLayoutText;
    public ImageView fixedLayoutIcon;
    public TextView fixedLayoutInfo;
    public ImageView fixedLayoutIv;
    public TextView fixedLayoutText;
    public ImageView guestLinkModeIv;
    public View modeSettingCl;
    public TextView modeSettingTitle;
    public Switch openTalkRoomSwitch;
    public int scene;
    public String source;
    public ImageView talkRoomModeIv;
    public int uiLayout;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/interact/audience/dialog/fragment/OpenLiveVideoTalkFragmentNew";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "OpenLiveVideoTalkFragmentNew";
    }

    public final ImageView getBigWindowLayoutIv() {
        return this.bigWindowLayoutIv;
    }

    public final View getBigWindowLayoutll() {
        return this.bigWindowLayoutll;
    }

    public final ImageView getDynamicLayoutIcon() {
        return this.dynamicLayoutIcon;
    }

    public final TextView getDynamicLayoutInfo() {
        return this.dynamicLayoutInfo;
    }

    public final ImageView getDynamicLayoutIv() {
        return this.dynamicLayoutIv;
    }

    public final TextView getDynamicLayoutText() {
        return this.dynamicLayoutText;
    }

    public final ImageView getFixedLayoutIcon() {
        return this.fixedLayoutIcon;
    }

    public final TextView getFixedLayoutInfo() {
        return this.fixedLayoutInfo;
    }

    public final ImageView getFixedLayoutIv() {
        return this.fixedLayoutIv;
    }

    public final TextView getFixedLayoutText() {
        return this.fixedLayoutText;
    }

    public final ImageView getGuestLinkModeIv() {
        return this.guestLinkModeIv;
    }

    public final View getModeSettingCl() {
        return this.modeSettingCl;
    }

    public final TextView getModeSettingTitle() {
        return this.modeSettingTitle;
    }

    public final Switch getOpenTalkRoomSwitch() {
        return this.openTalkRoomSwitch;
    }

    public final ImageView getTalkRoomModeIv() {
        return this.talkRoomModeIv;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LayoutType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LayoutType[] $VALUES;
        public static final LayoutType BigWindow;
        public static final LayoutType Dynamic;
        public static final LayoutType Fixed;

        public static EnumEntries<LayoutType> getEntries() {
            return $ENTRIES;
        }

        public static LayoutType[] values() {
            return (LayoutType[]) $VALUES.clone();
        }

        static {
            LayoutType layoutType = new LayoutType("BigWindow", 0);
            BigWindow = layoutType;
            LayoutType layoutType2 = new LayoutType("Dynamic", 1);
            Dynamic = layoutType2;
            LayoutType layoutType3 = new LayoutType("Fixed", 2);
            Fixed = layoutType3;
            LayoutType[] layoutTypeArr = {layoutType, layoutType2, layoutType3};
            $VALUES = layoutTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(layoutTypeArr);
        }

        public static LayoutType valueOf(String str) {
            return (LayoutType) Enum.valueOf(LayoutType.class, str);
        }

        public LayoutType(String str, int i) {
        }
    }

    public final void show() {
        Context context = this.activity;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            context = null;
        }
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        super.show(supportFragmentManager, "OpenLiveVideoTalkFragment");
    }

    private final void updateView() {
        boolean z = false;
        if (this.autoOpen) {
            if (this.scene == 8) {
                Switch r0 = this.openTalkRoomSwitch;
                if (r0 != null) {
                    r0.setChecked(true);
                }
                ImageView imageView = this.guestLinkModeIv;
                if (imageView != null) {
                    imageView.setBackgroundResource(R.drawable.__res_0x7f08728b);
                }
                ImageView imageView2 = this.talkRoomModeIv;
                if (imageView2 != null) {
                    imageView2.setBackground(null);
                }
                ImageView imageView3 = this.guestLinkModeIv;
                if (imageView3 != null) {
                    imageView3.setSelected(true);
                }
                ImageView imageView4 = this.talkRoomModeIv;
                if (imageView4 != null) {
                    imageView4.setSelected(false);
                }
                updateLayoutTextInfo();
                setLayoutChecked(this.uiLayout);
                TextView textView = this.modeSettingTitle;
                if (textView != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView);
                }
                View view = this.modeSettingCl;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIL(view);
                }
                if (this.uiLayout == 7) {
                    z = true;
                }
                sendLogSettingShow(z);
                return;
            }
            if (this.scene == 12) {
                Switch r02 = this.openTalkRoomSwitch;
                if (r02 != null) {
                    r02.setChecked(true);
                }
                ImageView imageView5 = this.guestLinkModeIv;
                if (imageView5 != null) {
                    imageView5.setBackground(null);
                }
                ImageView imageView6 = this.talkRoomModeIv;
                if (imageView6 != null) {
                    imageView6.setBackgroundResource(R.drawable.__res_0x7f08728b);
                }
                ImageView imageView7 = this.talkRoomModeIv;
                if (imageView7 != null) {
                    imageView7.setSelected(true);
                }
                ImageView imageView8 = this.guestLinkModeIv;
                if (imageView8 != null) {
                    imageView8.setSelected(false);
                }
                updateLayoutTextInfo();
                setLayoutChecked(this.uiLayout);
                TextView textView2 = this.modeSettingTitle;
                if (textView2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView2);
                }
                View view2 = this.modeSettingCl;
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(view2);
                }
                if (this.uiLayout == 2) {
                    z = true;
                }
                sendLogSettingShow(z);
                return;
            }
        }
        Switch r03 = this.openTalkRoomSwitch;
        if (r03 != null) {
            r03.setChecked(false);
        }
        TextView textView3 = this.modeSettingTitle;
        if (textView3 != null) {
            UtilityKotlinExtentionsKt.LJIJJ(textView3);
        }
        View view3 = this.modeSettingCl;
        if (view3 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJJ(view3);
    }

    public final void updateLayoutTextInfo() {
        if (this.scene == 8) {
            ImageView imageView = this.dynamicLayoutIcon;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f087271);
            }
            ImageView imageView2 = this.fixedLayoutIcon;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f087272);
            }
            TextView textView = this.dynamicLayoutInfo;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f11b231);
            }
            TextView textView2 = this.fixedLayoutInfo;
            if (textView2 != null) {
                textView2.setText(R.string.__res_0x7f11b235);
            }
            TextView textView3 = this.dynamicLayoutText;
            if (textView3 != null) {
                textView3.setText(R.string.__res_0x7f119b58);
            }
            TextView textView4 = this.fixedLayoutText;
            if (textView4 != null) {
                textView4.setText(R.string.__res_0x7f119b59);
            }
            updateBigWindowEntrance(this.scene);
            return;
        }
        ImageView imageView3 = this.dynamicLayoutIcon;
        if (imageView3 != null) {
            imageView3.setImageResource(R.drawable.__res_0x7f08728d);
        }
        ImageView imageView4 = this.fixedLayoutIcon;
        if (imageView4 != null) {
            imageView4.setImageResource(R.drawable.__res_0x7f08728e);
        }
        TextView textView5 = this.dynamicLayoutInfo;
        if (textView5 != null) {
            textView5.setText(R.string.__res_0x7f11b232);
        }
        TextView textView6 = this.fixedLayoutInfo;
        if (textView6 != null) {
            textView6.setText(R.string.__res_0x7f11b236);
        }
        TextView textView7 = this.dynamicLayoutText;
        if (textView7 != null) {
            textView7.setText(R.string.__res_0x7f119cd8);
        }
        TextView textView8 = this.fixedLayoutText;
        if (textView8 != null) {
            textView8.setText(R.string.__res_0x7f119cd9);
        }
        updateBigWindowEntrance(this.scene);
    }

    public final void setBigWindowLayoutIv(ImageView imageView) {
        this.bigWindowLayoutIv = imageView;
    }

    public final void setBigWindowLayoutll(View view) {
        this.bigWindowLayoutll = view;
    }

    public final void setDynamicLayoutIcon(ImageView imageView) {
        this.dynamicLayoutIcon = imageView;
    }

    public final void setDynamicLayoutInfo(TextView textView) {
        this.dynamicLayoutInfo = textView;
    }

    public final void setDynamicLayoutIv(ImageView imageView) {
        this.dynamicLayoutIv = imageView;
    }

    public final void setDynamicLayoutText(TextView textView) {
        this.dynamicLayoutText = textView;
    }

    public final void setFixedLayoutIcon(ImageView imageView) {
        this.fixedLayoutIcon = imageView;
    }

    public final void setFixedLayoutInfo(TextView textView) {
        this.fixedLayoutInfo = textView;
    }

    public final void setFixedLayoutIv(ImageView imageView) {
        this.fixedLayoutIv = imageView;
    }

    public final void setFixedLayoutText(TextView textView) {
        this.fixedLayoutText = textView;
    }

    public final void setGuestLinkModeIv(ImageView imageView) {
        this.guestLinkModeIv = imageView;
    }

    public final void setModeSettingCl(View view) {
        this.modeSettingCl = view;
    }

    public final void setModeSettingTitle(TextView textView) {
        this.modeSettingTitle = textView;
    }

    public final void setOpenTalkRoomSwitch(Switch r1) {
        this.openTalkRoomSwitch = r1;
    }

    public final void setTalkRoomModeIv(ImageView imageView) {
        this.talkRoomModeIv = imageView;
    }

    private final void putCommonParams(HashMap<String, String> map) {
        map.put("live_type", "video_live");
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        strLJJJJZI.toString();
        map.put("anchor_id", strLJJJJZI);
        String str = this.source;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("source");
            str = null;
        }
        map.put("request_page", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void sendLogSettingSwitch(java.lang.String r5) {
        /*
            r4 = this;
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r4.putCommonParams(r3)
            boolean r0 = r4.autoOpen
            if (r0 == 0) goto L34
            int r1 = r4.scene
            r0 = 12
            if (r1 != r0) goto L2b
            java.lang.String r1 = "party"
        L14:
            java.lang.String r0 = "function_type"
            r3.put(r0, r1)
            java.lang.String r0 = "action_type"
            r3.put(r0, r5)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r2 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "livesdk_anchor_livetakepage_chatroom_setting_switch"
            r2.sendLog(r0, r3, r1)
            return
        L2b:
            int r1 = r4.scene
            r0 = 8
            if (r1 != r0) goto L34
            java.lang.String r1 = "radio"
            goto L14
        L34:
            java.lang.String r1 = "live"
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.OpenLiveVideoTalkFragmentNew.sendLogSettingSwitch(java.lang.String):void");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("source");
            if (string == null) {
                string = "";
            }
            this.source = string;
            this.autoOpen = arguments.getBoolean("autoOpen");
            this.scene = arguments.getInt(Scene.SCENE_SERVICE);
            this.uiLayout = arguments.getInt("uiLayout");
        }
        setStyle(1, R.style.__res_0x7f120b79);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void sendLogSettingShow(boolean r5) {
        /*
            r4 = this;
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r4.putCommonParams(r3)
            boolean r0 = r4.autoOpen
            if (r0 == 0) goto L4d
            int r1 = r4.scene
            r0 = 12
            if (r1 != r0) goto L44
            java.lang.String r1 = "party"
        L14:
            java.lang.String r0 = "layout_type"
            r3.put(r0, r1)
            int r1 = r4.uiLayout
            r0 = 1
            if (r1 == r0) goto L41
            r0 = 5
            if (r1 == r0) goto L41
            java.lang.String r1 = "0"
        L23:
            java.lang.String r0 = "empty_seat_show"
            r3.put(r0, r1)
            if (r5 == 0) goto L3e
            java.lang.String r1 = "seat_fit"
        L2c:
            java.lang.String r0 = "default_layout_type"
            r3.put(r0, r1)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r2 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "livesdk_anchor_livetakepage_chatroom_setting_show"
            r2.sendLog(r0, r3, r1)
            return
        L3e:
            java.lang.String r1 = "normal"
            goto L2c
        L41:
            java.lang.String r1 = "1"
            goto L23
        L44:
            int r1 = r4.scene
            r0 = 8
            if (r1 != r0) goto L4d
            java.lang.String r1 = "radio"
            goto L14
        L4d:
            java.lang.String r1 = "live"
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.OpenLiveVideoTalkFragmentNew.sendLogSettingShow(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sendLogLayoutSwitch(java.lang.String r7) {
        /*
            r6 = this;
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r6.putCommonParams(r4)
            boolean r0 = r6.autoOpen
            if (r0 == 0) goto L58
            int r1 = r6.scene
            r0 = 12
            if (r1 != r0) goto L46
            java.lang.String r1 = "party"
        L14:
            java.lang.String r0 = "layout_type"
            r4.put(r0, r1)
            int r1 = r6.uiLayout
            r5 = 1
            if (r1 == r5) goto L43
            r0 = 5
            if (r1 == r0) goto L43
            java.lang.String r1 = "0"
        L23:
            java.lang.String r0 = "empty_seat_show"
            r4.put(r0, r1)
            java.lang.String r0 = "switch_type"
            r4.put(r0, r7)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r1] = r0
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r2[r5] = r0
            java.lang.String r0 = "livesdk_anchor_livetakepage_chatroom_layout_switch"
            r3.sendLog(r0, r4, r2)
            return
        L43:
            java.lang.String r1 = "1"
            goto L23
        L46:
            int r1 = r6.scene
            r0 = 8
            if (r1 != r0) goto L58
            int r1 = r6.uiLayout
            r0 = 102(0x66, float:1.43E-43)
            if (r1 != r0) goto L55
            java.lang.String r1 = "big_frame"
            goto L14
        L55:
            java.lang.String r1 = "radio"
            goto L14
        L58:
            java.lang.String r1 = "live"
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.OpenLiveVideoTalkFragmentNew.sendLogLayoutSwitch(java.lang.String):void");
    }

    public final void switchTalkRoom(boolean z) {
        String str;
        InterfaceC1882570yyq interfaceC1882570yyq = null;
        if (z) {
            this.autoOpen = true;
            if (this.scene == 0) {
                this.scene = 12;
            }
            if (this.uiLayout == 0) {
                this.uiLayout = 2;
            }
            InterfaceC1882570yyq interfaceC1882570yyq2 = this.callback;
            if (interfaceC1882570yyq2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
            } else {
                interfaceC1882570yyq = interfaceC1882570yyq2;
            }
            interfaceC1882570yyq.LIZ(this.scene, this.uiLayout, this.autoOpen);
        } else {
            this.autoOpen = false;
            InterfaceC1882570yyq interfaceC1882570yyq3 = this.callback;
            if (interfaceC1882570yyq3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
            } else {
                interfaceC1882570yyq = interfaceC1882570yyq3;
            }
            interfaceC1882570yyq.LIZ(0, 0, this.autoOpen);
        }
        updateView();
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        sendLogSettingSwitch(str);
    }

    public final void setLayoutChecked(int i) {
        LayoutType layoutType;
        if (i != 2 && i != 7) {
            if (i != 102) {
                layoutType = LayoutType.Fixed;
            } else {
                layoutType = LayoutType.BigWindow;
            }
        } else {
            layoutType = LayoutType.Dynamic;
        }
        int i2 = C1895530zJk.LIZ[layoutType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                ImageView imageView = this.bigWindowLayoutIv;
                if (imageView != null) {
                    imageView.setSelected(false);
                }
                ImageView imageView2 = this.bigWindowLayoutIv;
                if (imageView2 != null) {
                    imageView2.setBackground(null);
                }
                ImageView imageView3 = this.dynamicLayoutIv;
                if (imageView3 != null) {
                    imageView3.setSelected(false);
                }
                ImageView imageView4 = this.dynamicLayoutIv;
                if (imageView4 != null) {
                    imageView4.setBackground(null);
                }
                ImageView imageView5 = this.fixedLayoutIv;
                if (imageView5 != null) {
                    imageView5.setBackgroundResource(R.drawable.__res_0x7f08728b);
                }
                ImageView imageView6 = this.fixedLayoutIv;
                if (imageView6 != null) {
                    imageView6.setSelected(true);
                    return;
                }
                return;
            }
            ImageView imageView7 = this.bigWindowLayoutIv;
            if (imageView7 != null) {
                imageView7.setSelected(false);
            }
            ImageView imageView8 = this.bigWindowLayoutIv;
            if (imageView8 != null) {
                imageView8.setBackground(null);
            }
            ImageView imageView9 = this.dynamicLayoutIv;
            if (imageView9 != null) {
                imageView9.setBackgroundResource(R.drawable.__res_0x7f08728b);
            }
            ImageView imageView10 = this.dynamicLayoutIv;
            if (imageView10 != null) {
                imageView10.setSelected(true);
            }
            ImageView imageView11 = this.fixedLayoutIv;
            if (imageView11 != null) {
                imageView11.setSelected(false);
            }
            ImageView imageView12 = this.fixedLayoutIv;
            if (imageView12 == null) {
                return;
            }
            imageView12.setBackground(null);
            return;
        }
        ImageView imageView13 = this.bigWindowLayoutIv;
        if (imageView13 != null) {
            imageView13.setBackgroundResource(R.drawable.__res_0x7f08728b);
        }
        ImageView imageView14 = this.bigWindowLayoutIv;
        if (imageView14 != null) {
            imageView14.setSelected(true);
        }
        ImageView imageView15 = this.dynamicLayoutIv;
        if (imageView15 != null) {
            imageView15.setSelected(false);
        }
        ImageView imageView16 = this.dynamicLayoutIv;
        if (imageView16 != null) {
            imageView16.setBackground(null);
        }
        ImageView imageView17 = this.fixedLayoutIv;
        if (imageView17 != null) {
            imageView17.setSelected(false);
        }
        ImageView imageView18 = this.fixedLayoutIv;
        if (imageView18 == null) {
            return;
        }
        imageView18.setBackground(null);
    }

    private final void updateBigWindowEntrance(int i) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        LinearLayout.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        LinearLayout.LayoutParams layoutParams5;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams6;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.LayoutParams layoutParams7;
        ViewGroup.LayoutParams layoutParams8;
        LinearLayout.LayoutParams layoutParams9;
        LinearLayout.LayoutParams layoutParams10;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        Long value = new SSettingKey<Long>() { // from class: X.04Tl
        }.getValue();
        ViewGroup.LayoutParams layoutParams11 = null;
        if (value != null && value.longValue() == 2 && i == 8) {
            ImageView imageView = this.bigWindowLayoutIv;
            if (imageView != null) {
                UtilityKotlinExtentionsKt.LJIL(imageView);
            }
            View view = this.bigWindowLayoutll;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
            ImageView imageView2 = this.dynamicLayoutIv;
            if (imageView2 != null) {
                layoutParams6 = imageView2.getLayoutParams();
            } else {
                layoutParams6 = null;
            }
            if (layoutParams6 instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams6;
            } else {
                marginLayoutParams3 = null;
            }
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.leftMargin = C1621630sBy.LIZJ(2.0f);
            }
            ImageView imageView3 = this.fixedLayoutIv;
            if (imageView3 != null) {
                layoutParams7 = imageView3.getLayoutParams();
            } else {
                layoutParams7 = null;
            }
            if ((layoutParams7 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams7) != null) {
                marginLayoutParams4.leftMargin = C1621630sBy.LIZJ(2.0f);
            }
            TextView textView = this.dynamicLayoutText;
            if (textView != null) {
                layoutParams8 = textView.getLayoutParams();
            } else {
                layoutParams8 = null;
            }
            if (layoutParams8 instanceof LinearLayout.LayoutParams) {
                layoutParams9 = (LinearLayout.LayoutParams) layoutParams8;
            } else {
                layoutParams9 = null;
            }
            if (layoutParams9 != null) {
                layoutParams9.leftMargin = C1621630sBy.LIZJ(4.0f);
            }
            TextView textView2 = this.fixedLayoutText;
            if (textView2 != null) {
                layoutParams11 = textView2.getLayoutParams();
            }
            if ((layoutParams11 instanceof LinearLayout.LayoutParams) && (layoutParams10 = (LinearLayout.LayoutParams) layoutParams11) != null) {
                layoutParams10.leftMargin = C1621630sBy.LIZJ(4.0f);
            }
            TextView textView3 = this.dynamicLayoutText;
            if (textView3 != null) {
                textView3.setTextSize(11.0f);
            }
            TextView textView4 = this.fixedLayoutText;
            if (textView4 != null) {
                textView4.setTextSize(11.0f);
                return;
            }
            return;
        }
        ImageView imageView4 = this.bigWindowLayoutIv;
        if (imageView4 != null) {
            UtilityKotlinExtentionsKt.LJIJI(imageView4);
        }
        View view2 = this.bigWindowLayoutll;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view2);
        }
        ImageView imageView5 = this.dynamicLayoutIv;
        if (imageView5 != null) {
            layoutParams = imageView5.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams2.leftMargin = C1621630sBy.LIZJ(0.0f);
        }
        TextView textView5 = this.dynamicLayoutText;
        if (textView5 != null) {
            layoutParams2 = textView5.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 instanceof LinearLayout.LayoutParams) {
            layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams3 = null;
        }
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = C1621630sBy.LIZJ(8.0f);
        }
        ImageView imageView6 = this.fixedLayoutIv;
        if (imageView6 != null) {
            layoutParams4 = imageView6.getLayoutParams();
        } else {
            layoutParams4 = null;
        }
        if (layoutParams4 instanceof ConstraintLayout.LayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = C1621630sBy.LIZJ(14.0f);
        }
        TextView textView6 = this.fixedLayoutText;
        if (textView6 != null) {
            layoutParams11 = textView6.getLayoutParams();
        }
        if ((layoutParams11 instanceof LinearLayout.LayoutParams) && (layoutParams5 = (LinearLayout.LayoutParams) layoutParams11) != null) {
            layoutParams5.leftMargin = C1621630sBy.LIZJ(8.0f);
        }
        TextView textView7 = this.dynamicLayoutText;
        if (textView7 != null) {
            textView7.setTextSize(14.0f);
        }
        TextView textView8 = this.fixedLayoutText;
        if (textView8 == null) {
            return;
        }
        textView8.setTextSize(14.0f);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.guestLinkModeIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nca);
        this.talkRoomModeIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ncc);
        this.bigWindowLayoutIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m7__res_0x7f0a5893);
        this.dynamicLayoutIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m7__res_0x7f0a5894);
        this.fixedLayoutIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m8a);
        this.bigWindowLayoutll = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pk7);
        this.dynamicLayoutIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.obk);
        this.dynamicLayoutText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.obl);
        this.fixedLayoutIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.occ);
        this.fixedLayoutText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ocd);
        this.openTalkRoomSwitch = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zqn);
        this.modeSettingTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2kb_res_0x7f0ab9ab);
        this.modeSettingCl = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dp1);
        updateView();
        Switch r1 = this.openTalkRoomSwitch;
        if (r1 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r1, new CompoundButton.OnCheckedChangeListener() { // from class: X.0zJm
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    this.a.switchTalkRoom(z);
                }
            });
        }
        LiveAccessibilityHelper.LIZIZ(this.guestLinkModeIv, C1621630sBy.LJJIII(R.string.__res_0x7f119b55), true);
        LiveAccessibilityHelper.LIZIZ(this.talkRoomModeIv, C1621630sBy.LJJIII(R.string.__res_0x7f119cd7), true);
        LiveAccessibilityHelper.LIZIZ(this.dynamicLayoutIv, C1621630sBy.LJJIII(R.string.__res_0x7f119b22), true);
        LiveAccessibilityHelper.LIZIZ(this.fixedLayoutIv, C1621630sBy.LJJIII(R.string.__res_0x7f119b2f), true);
        ImageView imageView = this.guestLinkModeIv;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS74S0100000_37(this, 7));
        }
        ImageView imageView2 = this.talkRoomModeIv;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS74S0100000_37(this, 8));
        }
        ImageView imageView3 = this.bigWindowLayoutIv;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS74S0100000_37(this, 9));
        }
        ImageView imageView4 = this.dynamicLayoutIv;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS74S0100000_37(this, 10));
        }
        ImageView imageView5 = this.fixedLayoutIv;
        if (imageView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, new ACListenerS74S0100000_37(this, 11));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a51, viewGroup, false);
    }
}
