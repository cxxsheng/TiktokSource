package X;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.ui.LiveThemeCallback;
import com.bytedance.android.live.ui.LiveThemeController;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pl4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C658230Pl4 implements C0PV3, InterfaceC654430Pew {
    public final KtvContext a;
    public final ViewGroup b;
    public final HSImageView c;
    public final HSImageView d;
    public final C0PV5 e;
    public IVoiceLiveTheme f;
    public final C657820PkP g;
    public LiveThemeController h;
    public Function2<? super Boolean, ? super Long, Unit> i;
    public final String j;
    public final C658240Pl5 k;

    @Override // X.InterfaceC654430Pew
    public final Function2<Boolean, Long, Unit> getOneDrawCallback() {
        return this.i;
    }

    @Override // X.InterfaceC654460Pez
    public final String getTypeName() {
        return this.j;
    }

    public final void LIZJ() {
        Function2<? super Boolean, ? super Long, Unit> function2 = this.i;
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, Long.valueOf(System.currentTimeMillis()));
        }
        C657820PkP c657820PkP = this.g;
        if ((c657820PkP instanceof Drawable) && c657820PkP != null) {
            this.c.setImageDrawable(c657820PkP);
        }
    }

    @Override // X.InterfaceC654430Pew
    public final void setOneDrawCallback(Function2<? super Boolean, ? super Long, Unit> function2) {
        this.i = function2;
    }

    @Override // X.C0PV3
    public final void LIZ(AbstractC650060PUz state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof C0PV1) {
            LiveThemeController.Builder builder = new LiveThemeController.Builder();
            final boolean zIsAnchor = this.e.getRoomEntity().isAnchor();
            builder.setCallback(new LiveThemeCallback(zIsAnchor) { // from class: X.0C06
                public final boolean LIZ;
                public long LIZIZ;
                public VoiceLiveTheme LIZJ;
                public final Map<String, String> LIZLLL = new LinkedHashMap();

                {
                    this.LIZ = zIsAnchor;
                }

                @Override // com.bytedance.android.live.ui.LiveThemeCallback
                public final void onThemeEnd(IVoiceLiveTheme iVoiceLiveTheme) {
                    FlexModel flexOriginInstance;
                    VoiceLiveTheme voiceLiveTheme;
                    long jElapsedRealtime;
                    if (iVoiceLiveTheme != null) {
                        flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iVoiceLiveTheme);
                    } else {
                        flexOriginInstance = null;
                    }
                    if (flexOriginInstance instanceof VoiceLiveTheme) {
                        voiceLiveTheme = (VoiceLiveTheme) flexOriginInstance;
                    } else {
                        voiceLiveTheme = null;
                    }
                    if (this.LIZIZ > 0) {
                        jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZIZ;
                    } else {
                        jElapsedRealtime = 0;
                    }
                    LJ(jElapsedRealtime, voiceLiveTheme, false);
                    this.LIZJ = null;
                    this.LIZIZ = 0L;
                    ((LinkedHashMap) this.LIZLLL).clear();
                }

                @Override // com.bytedance.android.live.ui.LiveThemeCallback
                public final void onThemeStart(IVoiceLiveTheme iVoiceLiveTheme) throws IOException {
                    VoiceLiveTheme voiceLiveTheme;
                    FlexModel flexOriginInstance = null;
                    if (iVoiceLiveTheme != null) {
                        flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iVoiceLiveTheme);
                    }
                    if ((flexOriginInstance instanceof VoiceLiveTheme) && (voiceLiveTheme = (VoiceLiveTheme) flexOriginInstance) != null) {
                        int i = voiceLiveTheme.bgType;
                        boolean z = true;
                        if (i != 1) {
                            return;
                        }
                        if (!this.LIZ) {
                            LIZJ(i, voiceLiveTheme, true);
                        } else {
                            if (this.LIZJ == null) {
                                z = false;
                            }
                            LIZIZ(i, voiceLiveTheme, z);
                        }
                        this.LIZIZ = SystemClock.elapsedRealtime();
                        this.LIZJ = voiceLiveTheme;
                        LIZ(voiceLiveTheme);
                    }
                }

                @Override // com.bytedance.android.live.ui.LiveThemeCallback
                public final void onThemeChanged(IVoiceLiveTheme iVoiceLiveTheme) throws IOException {
                    FlexModel flexOriginInstance = null;
                    if (iVoiceLiveTheme != null) {
                        flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iVoiceLiveTheme);
                    }
                    if (flexOriginInstance instanceof VoiceLiveTheme) {
                        VoiceLiveTheme voiceLiveTheme = (VoiceLiveTheme) flexOriginInstance;
                        boolean z = false;
                        if (voiceLiveTheme != null) {
                            if (voiceLiveTheme.choosing) {
                                voiceLiveTheme.choosing = false;
                                return;
                            }
                            if (voiceLiveTheme.bgType != 1 || Intrinsics.areEqual(this.LIZJ, voiceLiveTheme)) {
                                return;
                            }
                            if (!this.LIZ) {
                                LIZJ(voiceLiveTheme.bgType, voiceLiveTheme, false);
                            } else {
                                if (this.LIZJ != null) {
                                    z = true;
                                }
                                LIZIZ(voiceLiveTheme.bgType, voiceLiveTheme, z);
                            }
                            long jElapsedRealtime = 0;
                            if (this.LIZIZ > 0) {
                                jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZIZ;
                            }
                            LJ(jElapsedRealtime, voiceLiveTheme, true);
                            this.LIZIZ = SystemClock.elapsedRealtime();
                            this.LIZJ = voiceLiveTheme;
                            LIZ(voiceLiveTheme);
                        }
                    }
                }

                public final void LIZ(VoiceLiveTheme voiceLiveTheme) {
                    LinkedHashMap linkedHashMap;
                    ((LinkedHashMap) this.LIZLLL).clear();
                    Map<String, String> map = this.LIZLLL;
                    String str = "dynamic";
                    if (this.LIZ) {
                        linkedHashMap = new LinkedHashMap();
                        String str2 = voiceLiveTheme.imageUri;
                        if (str2 == null) {
                            str2 = "";
                        }
                        linkedHashMap.put("pic_uri", str2);
                        linkedHashMap.put("template_id", String.valueOf(Long.valueOf(voiceLiveTheme.id)));
                        LIZLLL(1, linkedHashMap);
                        int i = voiceLiveTheme.formatType;
                        if (i == 1) {
                            str = "static";
                        } else if (i != 2) {
                            str = "";
                        }
                        linkedHashMap.put("pic_type", str);
                        linkedHashMap.put("play_mode", KtvLoggerHelper.LJJIIZ());
                    } else {
                        linkedHashMap = new LinkedHashMap();
                        String str3 = voiceLiveTheme.imageUri;
                        if (str3 == null) {
                            str3 = "";
                        }
                        linkedHashMap.put("pic_uri", str3);
                        linkedHashMap.put("template_id", String.valueOf(Long.valueOf(voiceLiveTheme.id)));
                        LIZLLL(1, linkedHashMap);
                        int i2 = voiceLiveTheme.formatType;
                        if (i2 == 1) {
                            str = "static";
                        } else if (i2 != 2) {
                            str = "";
                        }
                        linkedHashMap.put("pic_type", str);
                        linkedHashMap.put("play_mode", KtvLoggerHelper.LJJIIZ());
                    }
                    map.putAll(linkedHashMap);
                }

                public final void LIZLLL(int i, Map map) {
                    IRoom value;
                    InterfaceC1162204Zt<IRoom> room;
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 5) {
                                map.put("live_type", "voice_live");
                                map.put("function_type", "live");
                            }
                        } else {
                            map.put("live_type", "voice_live");
                            map.put("function_type", "radio");
                            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                            if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null) {
                                value = room.getValue();
                            } else {
                                value = null;
                            }
                            if (LinkMicPlayMode.isEqualOnVoice(value)) {
                                map.put("function_type", "party");
                            }
                        }
                    } else {
                        map.put("live_type", "voice_live");
                        map.put("function_type", "ktv");
                    }
                    map.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
                }

                public final void LIZIZ(int i, VoiceLiveTheme voiceLiveTheme, boolean z) {
                    Long lValueOf;
                    String str;
                    String str2;
                    Room currentRoom;
                    InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                    if (interfaceC1591810rPsLJIIJ != null && (currentRoom = interfaceC1591810rPsLJIIJ.getCurrentRoom()) != null) {
                        lValueOf = Long.valueOf(currentRoom.getId());
                    } else {
                        lValueOf = null;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                    currentUserIdStr.toString();
                    currentUserIdStr.toString();
                    linkedHashMap.put("anchor_id", currentUserIdStr);
                    String str3 = voiceLiveTheme.imageUri;
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    linkedHashMap.put("pic_uri", str3);
                    linkedHashMap.put("template_id", String.valueOf(voiceLiveTheme.id));
                    if (z) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("is_default", str);
                    if (lValueOf == null) {
                        linkedHashMap.put("event_page", "live_take_page");
                    } else {
                        linkedHashMap.put("event_page", "live_take_detail");
                    }
                    linkedHashMap.put("play_mode", C295200Bat.LIZ());
                    int i2 = voiceLiveTheme.formatType;
                    if (i2 != 1) {
                        if (i2 == 2) {
                            str4 = "dynamic";
                        }
                    } else {
                        str4 = "static";
                    }
                    linkedHashMap.put("pic_type", str4);
                    int i3 = voiceLiveTheme.bgType;
                    if (i3 != 3 && i3 != 4) {
                        str2 = "voice_live";
                    } else {
                        str2 = "video_live";
                    }
                    linkedHashMap.put("live_type", str2);
                    linkedHashMap.put("template_id", String.valueOf(Long.valueOf(voiceLiveTheme.id)));
                    LIZLLL(i, linkedHashMap);
                    if (lValueOf == null) {
                        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_select", linkedHashMap, new Object[0]);
                    } else {
                        linkedHashMap.put("room_id", lValueOf.toString());
                        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_select", linkedHashMap, IRoom.class);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZJ(int r14, com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme r15, boolean r16) throws java.io.IOException {
                    /*
                        r13 = this;
                        java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                        r2.<init>()
                        long r0 = r15.id
                        java.lang.String r0 = java.lang.String.valueOf(r0)
                        java.lang.String r6 = "template_id"
                        r2.put(r6, r0)
                        java.lang.String r1 = r15.imageUri
                        java.lang.String r4 = ""
                        if (r1 != 0) goto L17
                        r1 = r4
                    L17:
                        java.lang.String r0 = "pic_uri"
                        r2.put(r0, r1)
                        int r0 = r15.formatType
                        r1 = 2
                        r3 = 1
                        if (r0 == r3) goto Lb7
                        if (r0 != r1) goto L26
                        java.lang.String r4 = "dynamic"
                    L26:
                        java.lang.String r0 = "pic_type"
                        r2.put(r0, r4)
                        r13.LIZLLL(r14, r2)
                        long r4 = r15.id
                        java.lang.Long r0 = java.lang.Long.valueOf(r4)
                        java.lang.String r0 = java.lang.String.valueOf(r0)
                        r2.put(r6, r0)
                        if (r16 == 0) goto Lb2
                        X.0rPs r0 = X.C309360Bxj.LJIIJ()
                        if (r0 == 0) goto Laf
                        X.04Zt r0 = r0.getRoom()
                        if (r0 == 0) goto Laf
                        java.lang.Object r0 = r0.getValue()
                        com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
                        if (r0 == 0) goto Laf
                        com.bytedance.android.livesdk.link.model.ILinkerDetail r0 = r0.getLinkerDetail()
                        if (r0 == 0) goto Laf
                        java.util.List r4 = r0.getPlayModes()
                        if (r4 == 0) goto Laf
                        int r0 = r4.size()
                        if (r0 <= 0) goto Laf
                        kotlin.sequences.Sequence r4 = kotlin.collections.CollectionsKt.asSequence(r4)
                        r0 = 236(0xec, float:3.31E-43)
                        kotlin.jvm.internal.AFLambdaS358S0000000_6 r0 = kotlin.jvm.internal.AFLambdaS358S0000000_6.get$arr$(r0)
                        kotlin.jvm.internal.AFLambdaS358S0000000_6 r0 = (kotlin.jvm.internal.AFLambdaS358S0000000_6) r0
                        kotlin.sequences.Sequence r4 = kotlin.sequences.SequencesKt.map(r4, r0)
                        r0 = 237(0xed, float:3.32E-43)
                        kotlin.jvm.internal.AFLambdaS358S0000000_6 r0 = kotlin.jvm.internal.AFLambdaS358S0000000_6.get$arr$(r0)
                        kotlin.jvm.internal.AFLambdaS358S0000000_6 r0 = (kotlin.jvm.internal.AFLambdaS358S0000000_6) r0
                        kotlin.sequences.Sequence r4 = kotlin.sequences.SequencesKt.filter(r4, r0)
                        boolean r0 = kotlin.sequences.SequencesKt.none(r4)
                        if (r0 != 0) goto Laf
                        java.lang.String r5 = ","
                        java.lang.String r6 = "["
                        java.lang.String r7 = "]"
                        r8 = 0
                        r9 = 0
                        r11 = 56
                        r10 = r9
                        r12 = r9
                        java.lang.String r4 = kotlin.sequences.SequencesKt.joinToString$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                    L95:
                        java.lang.String r0 = "play_mode"
                        r2.put(r0, r4)
                        com.bytedance.android.livesdk.log.MiddlewareLiveLogger r5 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
                        java.lang.Object[] r4 = new java.lang.Object[r1]
                        r1 = 0
                        java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
                        r4[r1] = r0
                        java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
                        r4[r3] = r0
                        java.lang.String r0 = "livesdk_live_theme_show"
                        r5.sendLog(r0, r2, r4)
                        return
                    Laf:
                        java.lang.String r4 = "[normal]"
                        goto L95
                    Lb2:
                        java.lang.String r4 = com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJJIIZ()
                        goto L95
                    Lb7:
                        java.lang.String r4 = "static"
                        goto L26
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0C06.LIZJ(int, com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme, boolean):void");
                }

                public final void LJ(long j, VoiceLiveTheme voiceLiveTheme, boolean z) {
                    String str;
                    Long lValueOf;
                    if (this.LIZ) {
                        if (j != 0) {
                            Map<String, String> map = this.LIZLLL;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("");
                            sb.append(j);
                            map.put("duration", StringBuilderCache.release(sb));
                            Map<String, String> map2 = this.LIZLLL;
                            if (voiceLiveTheme != null) {
                                lValueOf = Long.valueOf(voiceLiveTheme.id);
                            } else {
                                lValueOf = null;
                            }
                            map2.put("template_id", String.valueOf(lValueOf));
                            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_select_duration", MapsKt__MapsKt.toMap(this.LIZLLL), IRoom.class, C274780Aj3.class);
                            return;
                        }
                        return;
                    }
                    if (j == 0) {
                        return;
                    }
                    Map<String, String> map3 = this.LIZLLL;
                    if (!z) {
                        if (voiceLiveTheme != null && voiceLiveTheme.changeByAnchor) {
                            voiceLiveTheme.changeByAnchor = false;
                            str = "anchor";
                        } else {
                            str = "leave";
                        }
                    } else {
                        str = "anchor";
                    }
                    map3.put("end_type", str);
                    Map<String, String> map4 = this.LIZLLL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("");
                    sb2.append(j);
                    map4.put("duration", StringBuilderCache.release(sb2));
                    MiddlewareLiveLogger.inst().sendLog("livesdk_live_theme_duration", MapsKt__MapsKt.toMap(this.LIZLLL), IRoom.class, C274780Aj3.class);
                }
            });
            LiveThemeController liveThemeControllerCreate = builder.create();
            this.h = liveThemeControllerCreate;
            if (liveThemeControllerCreate != null) {
                liveThemeControllerCreate.load(this.f);
                return;
            }
            return;
        }
        LiveThemeController liveThemeController = this.h;
        if (liveThemeController != null) {
            liveThemeController.unload(this.f);
        }
        this.h = null;
    }

    public final void LIZIZ(IVoiceLiveTheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.f = theme;
        boolean z = false;
        if (theme.getId() == ((Number) C0Q6W.o.getValue(null, C0Q6W.LIZ[246])).longValue()) {
            Boolean value = this.a.o.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                this.a.o.setValue(bool);
            }
            this.c.setController(null);
            this.c.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(theme.getPublicScreenColorValue()));
            IImageModel singleStaticBackground = theme.getSingleStaticBackground();
            if (singleStaticBackground == null) {
                singleStaticBackground = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
            }
            LIZLLL(this.d, singleStaticBackground);
            this.d.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.topToTop = R.id.n24;
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = C1621630sBy.LIZJ(85.0f);
                layoutParams2.bottomToBottom = R.id.n24;
                return;
            }
            return;
        }
        Boolean value2 = this.a.o.getValue();
        Boolean bool2 = Boolean.FALSE;
        if (!Intrinsics.areEqual(value2, bool2)) {
            this.a.o.setValue(bool2);
        }
        this.d.setVisibility(8);
        this.c.getHierarchy().setActualImageScaleType(new ScalingUtils.AbstractScaleType() { // from class: X.0Pm8
            @Override // com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType
            public final void getTransformImpl(Matrix outTransform, Rect parentRect, int i, int i2, float f, float f2, float f3, float f4) {
                Intrinsics.checkNotNullParameter(outTransform, "outTransform");
                Intrinsics.checkNotNullParameter(parentRect, "parentRect");
                float f5 = parentRect.left;
                float f6 = parentRect.top;
                outTransform.setScale(f3, f4);
                outTransform.postTranslate(f5 + 0.5f, f6 + 0.5f);
            }
        });
        if (this.e.getRoomEntity().isAnchor()) {
            z = true;
        }
        if (theme.getId() != C0Q6W.LJJLIIIIJ() && KtvSettingHelper.LIZ()) {
            if (LiveAudioBgConfig.useStaticBackground(z) && VoiceLiveTheme.isImageModelValid(theme.getSingleStaticBackground())) {
                IImageModel singleStaticBackground2 = theme.getSingleStaticBackground();
                if (singleStaticBackground2 == null) {
                    singleStaticBackground2 = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                }
                LIZLLL(null, singleStaticBackground2);
            } else if (VoiceLiveTheme.isImageModelValid(theme.getAnimatedBackground())) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, theme.getAnimatedBackground()));
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(this.k);
                this.c.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            } else {
                LIZJ();
            }
        } else {
            String bgImage = C668970Q5s.LJJJJLL().getBgImage();
            if (theme.getId() == C668970Q5s.LJJJJLL().getId() && !TextUtils.isEmpty(bgImage)) {
                ImageLoader.LJIIJ(this.c, bgImage);
                Function2<? super Boolean, ? super Long, Unit> function2 = this.i;
                if (function2 != null) {
                    function2.invoke(bool2, Long.valueOf(System.currentTimeMillis()));
                }
            } else {
                LIZJ();
            }
        }
        LiveThemeController liveThemeController = this.h;
        if (liveThemeController != null) {
            liveThemeController.changeTheme(theme);
        }
    }

    @Override // X.C0PV3
    public void onEvent(C0PUI c0pui, AbstractC650060PUz abstractC650060PUz) {
        C0PV4.onEvent(this, c0pui, abstractC650060PUz);
    }

    public final void LIZLLL(HSImageView hSImageView, IImageModel iImageModel) {
        if (hSImageView == null) {
            hSImageView = this.c;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, iImageModel));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.c.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(this.k);
        hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Pl5] */
    public C658230Pl4(KtvContext ktvContext, ViewGroup viewGroup, HSImageView bgView, HSImageView ktvBackground, C0PV5 dataEntity) {
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(bgView, "bgView");
        Intrinsics.checkNotNullParameter(ktvBackground, "ktvBackground");
        Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
        this.a = ktvContext;
        this.b = viewGroup;
        this.c = bgView;
        this.d = ktvBackground;
        this.e = dataEntity;
        this.g = ktvContext.p;
        this.j = "background";
        this.k = new BaseControllerListener<ImageInfo>() { // from class: X.0Pl5
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                this.LIZ.LIZJ();
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                Function2<? super Boolean, ? super Long, Unit> function2 = this.LIZ.i;
                if (function2 != null) {
                    function2.invoke(Boolean.FALSE, Long.valueOf(System.currentTimeMillis()));
                }
                super.onFinalImageSet(str, obj, animatable);
            }
        };
    }
}
