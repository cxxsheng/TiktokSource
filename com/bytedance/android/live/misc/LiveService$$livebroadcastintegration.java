package com.bytedance.android.live.misc;

import com.bytedance.android.live.broadcast.BroadcastInitService;
import com.bytedance.android.live.broadcast.api.scope.global.IBroadcastInitService;
import com.bytedance.android.live.utility.ServiceManager;

/* loaded from: classes25.dex */
public class LiveService$$livebroadcastintegration {
    public static void registerP0Service() {
        ServiceManager.registerService(IBroadcastInitService.class, new BroadcastInitService());
    }

    public static void registerP1Service() {
        ServiceManager.registerService(IBroadcastInitService.class, new BroadcastInitService());
    }

    public static void registerService() {
        ServiceManager.registerService(IBroadcastInitService.class, new BroadcastInitService());
    }
}
