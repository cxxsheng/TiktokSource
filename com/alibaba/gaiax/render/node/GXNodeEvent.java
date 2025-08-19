package com.alibaba.gaiax.render.node;

import X.C0XNL;
import android.view.View;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.api.GXIEventListener;
import com.alibaba.gaiax.api.GXITrackListener;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.model.GXGesture;
import com.alibaba.gaiax.model.GXTemplateData;
import com.alibaba.gaiax.model.GXTrack;
import com.alibaba.gaiax.template.GXEventBinding;
import com.alibaba.gaiax.template.GXIExpression;
import com.alibaba.gaiax.template.GXTrackBinding;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXNodeEvent implements GXINodeEvent {
    @Override // com.alibaba.gaiax.render.node.GXINodeEvent
    public void addDataBindingEvent(final GXTemplateContext gxTemplateContext, final GXNode gxNode, final JSONObject templateData) {
        final String strOptString;
        View view;
        View view2;
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        GXEventBinding eventBinding = gxNode.getTemplateNode().getEventBinding();
        if (eventBinding != null) {
            Object objValue = eventBinding.getEvent().value(templateData);
            if (!(objValue instanceof JSONObject)) {
                objValue = null;
            }
            final JSONObject jSONObject = (JSONObject) objValue;
            if (jSONObject != null) {
                if (!jSONObject.has("type") || (strOptString = jSONObject.optString("type", null)) == null) {
                    strOptString = "tap";
                }
                int iHashCode = strOptString.hashCode();
                if (iHashCode != 114595) {
                    if (iHashCode == 143756103 && strOptString.equals("longpress") && (view2 = gxNode.getView()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view2, new View.OnLongClickListener() { // from class: com.alibaba.gaiax.render.node.GXNodeEvent.addDataBindingEvent.2
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view3) {
                                return com_alibaba_gaiax_render_node_GXNodeEvent$addDataBindingEvent$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onLongClick(this, view3);
                            }

                            public final boolean com_alibaba_gaiax_render_node_GXNodeEvent$addDataBindingEvent$2__onLongClick$___twin___(View view3) {
                                Object objValue2;
                                GXTemplateData templateData2;
                                GXITrackListener trackListener;
                                GXIExpression track;
                                GXIEventListener eventListener;
                                GXTemplateData templateData3 = gxTemplateContext.getTemplateData();
                                if (templateData3 != null && (eventListener = templateData3.getEventListener()) != null) {
                                    GXGesture gXGesture = new GXGesture();
                                    gXGesture.setGestureType(strOptString);
                                    gXGesture.setView(gxNode.getView());
                                    gXGesture.setEventParams(jSONObject);
                                    gXGesture.setNodeId(gxNode.getTemplateNode().getLayer().getId());
                                    gXGesture.setTemplateItem(gxTemplateContext.getTemplateItem());
                                    gXGesture.setIndex(-1);
                                    eventListener.onGestureEvent(gXGesture);
                                }
                                GXTrackBinding trackBinding = gxNode.getTemplateNode().getTrackBinding();
                                Object obj = null;
                                if (trackBinding != null && (track = trackBinding.getTrack()) != null) {
                                    objValue2 = track.value(templateData);
                                } else {
                                    objValue2 = null;
                                }
                                if (objValue2 instanceof JSONObject) {
                                    obj = objValue2;
                                }
                                JSONObject jSONObject2 = (JSONObject) obj;
                                if (jSONObject2 != null && (templateData2 = gxTemplateContext.getTemplateData()) != null && (trackListener = templateData2.getTrackListener()) != null) {
                                    GXTrack gXTrack = new GXTrack();
                                    gXTrack.setView(gxNode.getView());
                                    gXTrack.setTrackParams(jSONObject2);
                                    gXTrack.setNodeId(gxNode.getTemplateNode().getLayer().getId());
                                    gXTrack.setTemplateItem(gxTemplateContext.getTemplateItem());
                                    gXTrack.setIndex(-1);
                                    trackListener.onManualClickTrackEvent(gXTrack);
                                    return true;
                                }
                                return true;
                            }

                            public static boolean com_alibaba_gaiax_render_node_GXNodeEvent$addDataBindingEvent$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onLongClick(AnonymousClass2 anonymousClass2, View view3) {
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    return com_alibaba_gaiax_render_node_GXNodeEvent$addDataBindingEvent$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick(anonymousClass2, view3);
                                }
                                OperateMonitor.onLongClick(view3, anonymousClass2.getClass().getName());
                                return com_alibaba_gaiax_render_node_GXNodeEvent$addDataBindingEvent$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick(anonymousClass2, view3);
                            }

                            public static boolean com_alibaba_gaiax_render_node_GXNodeEvent$addDataBindingEvent$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick(AnonymousClass2 anonymousClass2, View view3) {
                                String simpleName;
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",3,");
                                        sb.append(anonymousClass2.toString());
                                        sb.append(',');
                                        if (view3 == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view3.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
                                    }
                                } catch (Exception unused) {
                                }
                                Boolean boolValueOf = Boolean.valueOf(anonymousClass2.com_alibaba_gaiax_render_node_GXNodeEvent$addDataBindingEvent$2__onLongClick$___twin___(view3));
                                if (boolValueOf != null) {
                                    return boolValueOf.booleanValue();
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        });
                        return;
                    }
                    return;
                }
                if (!strOptString.equals("tap") || (view = gxNode.getView()) == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.alibaba.gaiax.render.node.GXNodeEvent.addDataBindingEvent.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ViewEventTracker.onViewClick(view3);
                        com_alibaba_gaiax_render_node_GXNodeEvent$addDataBindingEvent$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view3);
                    }

                    public final void com_alibaba_gaiax_render_node_GXNodeEvent$addDataBindingEvent$1__onClick$___twin___(View view3) {
                        Object objValue2;
                        GXTemplateData templateData2;
                        GXITrackListener trackListener;
                        GXIExpression track;
                        GXIEventListener eventListener;
                        GXTemplateData templateData3 = gxTemplateContext.getTemplateData();
                        if (templateData3 != null && (eventListener = templateData3.getEventListener()) != null) {
                            GXGesture gXGesture = new GXGesture();
                            gXGesture.setGestureType(strOptString);
                            gXGesture.setView(gxNode.getView());
                            gXGesture.setEventParams(jSONObject);
                            gXGesture.setNodeId(gxNode.getTemplateNode().getLayer().getId());
                            gXGesture.setTemplateItem(gxTemplateContext.getTemplateItem());
                            gXGesture.setIndex(-1);
                            eventListener.onGestureEvent(gXGesture);
                        }
                        GXTrackBinding trackBinding = gxNode.getTemplateNode().getTrackBinding();
                        Object obj = null;
                        if (trackBinding != null && (track = trackBinding.getTrack()) != null) {
                            objValue2 = track.value(templateData);
                        } else {
                            objValue2 = null;
                        }
                        if (objValue2 instanceof JSONObject) {
                            obj = objValue2;
                        }
                        JSONObject jSONObject2 = (JSONObject) obj;
                        if (jSONObject2 != null && (templateData2 = gxTemplateContext.getTemplateData()) != null && (trackListener = templateData2.getTrackListener()) != null) {
                            GXTrack gXTrack = new GXTrack();
                            gXTrack.setView(gxNode.getView());
                            gXTrack.setTrackParams(jSONObject2);
                            gXTrack.setNodeId(gxNode.getTemplateNode().getLayer().getId());
                            gXTrack.setTemplateItem(gxTemplateContext.getTemplateItem());
                            gXTrack.setIndex(-1);
                            trackListener.onManualClickTrackEvent(gXTrack);
                        }
                    }

                    public static void com_alibaba_gaiax_render_node_GXNodeEvent$addDataBindingEvent$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view3) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_alibaba_gaiax_render_node_GXNodeEvent$addDataBindingEvent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view3);
                        } else {
                            OperateMonitor.onClick(view3, anonymousClass1.getClass().getName());
                            com_alibaba_gaiax_render_node_GXNodeEvent$addDataBindingEvent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view3);
                        }
                    }

                    public static void com_alibaba_gaiax_render_node_GXNodeEvent$addDataBindingEvent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view3) {
                        String simpleName;
                        anonymousClass1.com_alibaba_gaiax_render_node_GXNodeEvent$addDataBindingEvent$1__onClick$___twin___(view3);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(anonymousClass1.toString());
                                sb.append(',');
                                if (view3 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view3.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        }
    }
}
