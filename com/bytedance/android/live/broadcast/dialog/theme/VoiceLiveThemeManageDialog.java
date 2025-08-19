package com.bytedance.android.live.broadcast.dialog.theme;

import X.C0BTH;
import X.C0C46;
import X.C0C47;
import X.C0Q7I;
import X.C0QC0;
import X.C1480900oWz;
import X.C295200Bat;
import X.C297850BfA;
import X.C309360Bxj;
import X.C310470BzW;
import X.InterfaceC1162204Zt;
import X.InterfaceC310640Bzn;
import Y.ACListenerS242S0200000_6;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.audio.VoiceLiveThemeManager;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS943S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VoiceLiveThemeManageDialog extends CommonBottomDialog implements InterfaceC310640Bzn, C0QC0 {
    public static final C0C46 Companion = new Object() { // from class: X.0C46
    };
    public static boolean isShowing;
    public int bgType;
    public String eventPage;
    public final C0Q7I imagePicker;
    public final boolean isPreview;
    public VoiceLiveThemeAdapter themeAdapter;
    public final VoiceLiveThemeManager themeManager;
    public final List<C0C47> themePanelListeners;
    public IVoiceLiveTheme themeWhenAttach;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3acb;
    }

    @Override // X.InterfaceC310640Bzn
    public void onError(int i) {
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        isShowing = true;
        super.onAttachedToWindow();
        VoiceLiveThemeAdapter voiceLiveThemeAdapter = this.themeAdapter;
        if (voiceLiveThemeAdapter != null) {
            voiceLiveThemeAdapter.h = false;
        }
        int i = this.bgType;
        if (i == 100) {
            this.themeManager.LJIIZILJ(i, new ALambdaS943S0100000_6(this, 0));
        } else {
            this.themeManager.LJIILJJIL(i, new ALambdaS943S0100000_6(this, 1));
        }
        adjustMargin(this.bgType);
    }

    public final void showUgcButtonIfNeeded() {
        if (this.themeManager.LJIL(this.bgType) && this.bgType != 3) {
            findViewById(R.id._0f0_res_0x7f0aac55).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._0f0_res_0x7f0aac55), new ACListenerS40S0100000_2(this, 217));
        } else {
            findViewById(R.id._0f0_res_0x7f0aac55).setVisibility(8);
        }
    }

    @Override // X.InterfaceC310640Bzn
    public void addTheme() {
        IRoom value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("anchor_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        C0BTH.LIZIZ(linkedHashMap);
        C0BTH.LIZ.getClass();
        C0BTH.LIZLLL(linkedHashMap);
        linkedHashMap.put("play_mode", C295200Bat.LIZ());
        String functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
        if (functionType2 == null) {
            functionType2 = "";
        }
        linkedHashMap.put("function_type2", functionType2);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        boolean z = true;
        if (value != null) {
            linkedHashMap.put("event_page", "live_take_detail");
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_upload_click", linkedHashMap, IRoom.class);
        } else {
            linkedHashMap.put("live_type", "voice_live");
            linkedHashMap.put("event_page", "live_take_page");
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_upload_click", linkedHashMap, new Object[0]);
        }
        C0Q7I c0q7i = this.imagePicker;
        if (c0q7i != null) {
            boolean zLJIL = this.themeManager.LJIL(this.bgType);
            VoiceLiveThemeManager voiceLiveThemeManager = this.themeManager;
            int i = this.bgType;
            Integer value2 = voiceLiveThemeManager.LIZLLL.LIZ(i).LIZLLL().getValue();
            if (value2 == null || value2.intValue() != 2 || i == 3) {
                z = false;
            }
            ((C1480900oWz) c0q7i).LJIJ(this.bgType, zLJIL, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00bb  */
    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDetachedFromWindow() {
        /*
            r9 = this;
            super.onDetachedFromWindow()
            com.bytedance.android.live.broadcast.audio.VoiceLiveThemeManager r1 = r9.themeManager
            int r0 = r9.bgType
            com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme r5 = r1.LJIIIZ(r0)
            if (r5 != 0) goto Le
            return
        Le:
            java.lang.String r0 = r5.getImageUri()
            r8 = 0
            r6 = 1
            if (r0 == 0) goto Lbe
            int r0 = r0.length()
            if (r0 == 0) goto Lbe
            r0 = 0
        L1d:
            r4 = 0
            if (r0 != 0) goto Lbb
            com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme r0 = r9.themeWhenAttach
            if (r0 == 0) goto Lb8
            java.lang.String r1 = r0.getImageUri()
        L28:
            java.lang.String r0 = r5.getImageUri()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lbb
            r7 = 1
        L33:
            java.lang.String r0 = r5.getLocalPath()
            if (r0 == 0) goto L52
            int r0 = r0.length()
            if (r0 == 0) goto L52
            com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme r0 = r9.themeWhenAttach
            if (r0 == 0) goto Lb6
            java.lang.String r1 = r0.getLocalPath()
        L47:
            java.lang.String r0 = r5.getLocalPath()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L52
            r7 = 1
        L52:
            com.bytedance.android.live.broadcast.dialog.theme.VoiceLiveThemeAdapter r0 = r9.themeAdapter
            if (r0 == 0) goto L58
            r0.h = r6
        L58:
            boolean r0 = r9.isPreview
            if (r0 != 0) goto La1
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.getCurrentRoom()
            if (r0 == 0) goto Lc1
            long r2 = r0.getRoomId()
            com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme r0 = r9.themeWhenAttach
            if (r0 == 0) goto L71
            r9.notifyThemeRealSelected(r0, r5)
        L71:
            com.bytedance.android.live.broadcast.audio.VoiceLiveThemeManager r1 = r9.themeManager
            int r0 = r9.bgType
            com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme r0 = r1.LJI(r0)
            if (r0 == 0) goto Lb4
            int r0 = r0.getImageType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L83:
            if (r7 == 0) goto L9a
            if (r0 == 0) goto La1
            int r0 = r0.intValue()
            if (r0 != r6) goto La1
            r0 = 2131405909(0x7f0aac55, float:1.8432826E38)
            android.view.View r0 = r9.findViewById(r0)
            int r0 = r0.getVisibility()
            if (r0 == 0) goto La1
        L9a:
            com.bytedance.android.live.broadcast.audio.VoiceLiveThemeManager r1 = r9.themeManager
            int r0 = r9.bgType
            r1.LJIIIIZZ(r2, r5, r0)
        La1:
            r9.themeWhenAttach = r4
            com.bytedance.android.live.broadcast.dialog.theme.VoiceLiveThemeAdapter r1 = r9.themeAdapter
            if (r1 == 0) goto Lb1
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme> r0 = r1.f
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            r1.notifyDataSetChanged()
        Lb1:
            com.bytedance.android.live.broadcast.dialog.theme.VoiceLiveThemeManageDialog.isShowing = r8
            return
        Lb4:
            r0 = r4
            goto L83
        Lb6:
            r1 = r4
            goto L47
        Lb8:
            r1 = r4
            goto L28
        Lbb:
            r7 = 0
            goto L33
        Lbe:
            r0 = 1
            goto L1d
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.dialog.theme.VoiceLiveThemeManageDialog.onDetachedFromWindow():void");
    }

    @Override // X.C0QC0
    public void refreshThemeList() {
        VoiceLiveThemeAdapter voiceLiveThemeAdapter = this.themeAdapter;
        if (voiceLiveThemeAdapter != null && !voiceLiveThemeAdapter.h) {
            VoiceLiveThemeManager voiceLiveThemeManager = voiceLiveThemeAdapter.b;
            int i = voiceLiveThemeAdapter.d;
            IVoiceLiveTheme value = voiceLiveThemeManager.LIZLLL.LIZ(i).LIZ().getValue();
            int i2 = 0;
            if (value != null) {
                ArrayList<IVoiceLiveTheme> arrayListLJIJ = voiceLiveThemeManager.LJIJ(i);
                String imageUri = value.getImageUri();
                if (imageUri != null && imageUri.length() != 0) {
                    Iterator<IVoiceLiveTheme> it = arrayListLJIJ.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(value.getImageUri(), it.next().getImageUri())) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    i2 = -1;
                } else {
                    String localPath = value.getLocalPath();
                    if (localPath != null && localPath.length() != 0) {
                        Iterator<IVoiceLiveTheme> it2 = arrayListLJIJ.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual(value.getLocalPath(), it2.next().getLocalPath())) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                        i2 = -1;
                    }
                }
            }
            voiceLiveThemeAdapter.g = i2;
            ((ArrayList) voiceLiveThemeAdapter.f).clear();
            ArrayList<IVoiceLiveTheme> arrayListLJIJ2 = voiceLiveThemeAdapter.b.LJIJ(voiceLiveThemeAdapter.d);
            IVoiceLiveTheme iVoiceLiveThemeLLLLIL = VoiceLiveThemeAdapter.LLLLIL(arrayListLJIJ2);
            if (iVoiceLiveThemeLLLLIL != null) {
                iVoiceLiveThemeLLLLIL.getPlayMode();
            }
            ((ArrayList) voiceLiveThemeAdapter.f).addAll(arrayListLJIJ2);
            voiceLiveThemeAdapter.notifyDataSetChanged();
        }
    }

    @Override // X.C0QC0
    public void registerPanelListener(C0C47 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.themePanelListeners.add(listener);
    }

    @Override // X.C0QC0
    public void setEventPage(String str) {
        this.eventPage = str;
        VoiceLiveThemeAdapter voiceLiveThemeAdapter = this.themeAdapter;
        if (voiceLiveThemeAdapter != null) {
            voiceLiveThemeAdapter.e = str;
        }
    }

    @Override // X.C0QC0
    public void unregisterPanelListener(C0C47 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.themePanelListeners.remove(listener);
    }

    @Override // X.C0QC0
    public void updateBgType(int i) {
        this.bgType = i;
        VoiceLiveThemeAdapter voiceLiveThemeAdapter = this.themeAdapter;
        if (voiceLiveThemeAdapter != null) {
            voiceLiveThemeAdapter.d = i;
        }
    }

    public final void realDeleteTheme(IVoiceLiveTheme iVoiceLiveTheme) {
        long roomId;
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            roomId = currentRoom.getRoomId();
        } else {
            roomId = 0;
        }
        this.themeManager.LJIJJ(roomId, iVoiceLiveTheme);
    }

    private final void adjustMargin(int i) {
        ViewGroup.LayoutParams layoutParams;
        View viewFindViewById = findViewById(R.id.wqz);
        ViewGroup.LayoutParams layoutParams2 = null;
        if (viewFindViewById != null) {
            layoutParams = viewFindViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            int i2 = (int) (getContext().getResources().getDisplayMetrics().density * 12);
            View viewFindViewById2 = findViewById(R.id.wqz);
            if (viewFindViewById2 != null) {
                layoutParams2 = viewFindViewById2.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.leftMargin = i2;
            marginLayoutParams.rightMargin = i2;
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(true);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        VoiceLiveThemeManager voiceLiveThemeManager = VoiceLiveThemeManager.LJIIL;
        this.themeAdapter = new VoiceLiveThemeAdapter(context, VoiceLiveThemeManager.LJIIL, this, this.bgType, this.eventPage);
        ((RecyclerView) findViewById(R.id.wqz)).setAdapter(this.themeAdapter);
        ((RecyclerView) findViewById(R.id.wqz)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        showUgcButtonIfNeeded();
    }

    @Override // X.InterfaceC310640Bzn
    public void deleteTheme(IVoiceLiveTheme theme) {
        Long lValueOf;
        String str;
        Intrinsics.checkNotNullParameter(theme, "theme");
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            lValueOf = Long.valueOf(currentRoom.getRoomId());
        } else {
            lValueOf = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("anchor_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("pic_uri", theme.getImageUri());
        linkedHashMap.put("template_id", String.valueOf(theme.getId()));
        if (lValueOf == null) {
            linkedHashMap.put("event_page", "live_take_page");
        } else {
            linkedHashMap.put("event_page", "live_take_detail");
        }
        int formatType = theme.getFormatType();
        if (formatType != 1) {
            if (formatType != 2) {
                str = "";
            } else {
                str = "dynamic";
            }
        } else {
            str = "static";
        }
        linkedHashMap.put("pic_type", str);
        C310470BzW.LIZJ(linkedHashMap);
        C0BTH.LIZ.getClass();
        C0BTH.LJ(linkedHashMap);
        if (lValueOf == null) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_delect_click", linkedHashMap, new Object[0]);
        } else {
            linkedHashMap.put("room_id", lValueOf.toString());
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_delect_click", linkedHashMap, IRoom.class);
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 0);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LIZ = 5;
        c297850BfA.LJIIJ = false;
        builder.LJI(R.string.__res_0x7f11b13c);
        builder.LIZIZ(0, R.string.__res_0x7f118e5e, new DialogInterface.OnClickListener() { // from class: X.0C45
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.LIZIZ(1, R.string.__res_0x7f11948f, new ACListenerS242S0200000_6(this, theme, 0));
        builder.LJII();
    }

    private final void notifyThemeRealSelected(IVoiceLiveTheme iVoiceLiveTheme, IVoiceLiveTheme iVoiceLiveTheme2) {
        Iterator<T> it = this.themePanelListeners.iterator();
        while (it.hasNext()) {
            ((C0C47) it.next()).Ld(iVoiceLiveTheme, iVoiceLiveTheme2);
        }
    }

    @Override // X.InterfaceC310640Bzn
    public void onThemeSelect(IVoiceLiveTheme theme, int i) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        theme.setChoosing(true);
        this.themeManager.LIZJ(theme, this.bgType);
        VoiceLiveThemeAdapter voiceLiveThemeAdapter = this.themeAdapter;
        if (voiceLiveThemeAdapter != null) {
            voiceLiveThemeAdapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceLiveThemeManageDialog(Context context, boolean z, String str, C0Q7I c0q7i, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isPreview = z;
        this.eventPage = str;
        this.imagePicker = c0q7i;
        this.bgType = i;
        VoiceLiveThemeManager voiceLiveThemeManager = VoiceLiveThemeManager.LJIIL;
        this.themeManager = VoiceLiveThemeManager.LJIIL;
        this.themePanelListeners = new ArrayList();
    }
}
